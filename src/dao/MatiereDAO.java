package dao;

import model.Enseignant;
import model.Matiere;
import model.enums.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatiereDAO {

    private final Connection cnx = SingletonConnection.getInstance();
    private final EnseignantDAO ensDao = new EnseignantDAO();

    /* Gestion propre des erreurs*/
    private String lastError;
    public String getLastError() { return lastError; }
    private boolean fail(String msg) { lastError = msg; return false; }


    /*  INSERT */
    public boolean insert(Matiere m) {

        String sql = """
            INSERT INTO matieres
            (nom, enseignant_id, niveau, filiere, mode_projet, type_projet, evaluation)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setInt(2, m.getEnseignant().getId());
            ps.setString(3, m.getNiveau().name());
            ps.setString(4, m.getFiliere().name());
            ps.setString(5, m.getModeProjet().name());
            ps.setString(6, m.getTypeProjet().name());
            ps.setString(7, m.getEvaluation().name());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return fail("Erreur SQL Insert Matiere: " + e.getMessage());
        }
    }


    /*  UPDATE*/
    public boolean update(Matiere m) {

        String sql = """
            UPDATE matieres SET 
                nom=?, enseignant_id=?, niveau=?, filiere=?, 
                mode_projet=?, type_projet=?, evaluation=?
            WHERE id=?
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setInt(2, m.getEnseignant().getId());
            ps.setString(3, m.getNiveau().name());
            ps.setString(4, m.getFiliere().name());
            ps.setString(5, m.getModeProjet().name());
            ps.setString(6, m.getTypeProjet().name());
            ps.setString(7, m.getEvaluation().name());
            ps.setInt(8, m.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return fail("Erreur SQL Update Matiere: " + e.getMessage());
        }
    }


    /*  DELETE*/
    public boolean delete(int id) {
        try (PreparedStatement ps = cnx.prepareStatement("DELETE FROM matieres WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return fail("Erreur SQL Delete Matiere: " + e.getMessage());
        }
    }


    /* GET BY ID*/
    public Matiere getById(int id) {

        String sql = "SELECT * FROM matieres WHERE id = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);

        } catch (SQLException e) {
            fail("Erreur SQL getById(): " + e.getMessage());
        }

        return null;
    }


    /*GET BY ENSEIGNANT*/
    public List<Matiere> getByEnseignant(int enseignantId) {
        List<Matiere> list = new ArrayList<>();

        String sql = """
            SELECT m.*
            FROM matieres m
            WHERE m.enseignant_id = ?
            ORDER BY m.nom ASC
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, enseignantId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) list.add(map(rs));

        } catch (SQLException e) {
            fail("Erreur SQL getByEnseignant(): " + e.getMessage());
        }

        return list;
    }


    /* GET FOR ETUDIANT (filtré) */
    public List<Matiere> getForEtudiant(String filiere, String niveau) {

        List<Matiere> list = new ArrayList<>();

        String sql = """
            SELECT * FROM matieres
            WHERE filiere = ? 
              AND niveau = ?
              AND (mode_projet = 'ETUD_ONLY' OR mode_projet = 'MIXED')
            ORDER BY nom ASC
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, filiere);
            ps.setString(2, niveau);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(map(rs));

        } catch (SQLException e) {
            fail("Erreur SQL getForEtudiant(): " + e.getMessage());
        }

        return list;
    }


    /*GET ALL */
    public List<Matiere> getAll() {

        List<Matiere> list = new ArrayList<>();

        try (Statement st = cnx.createStatement()) {

            ResultSet rs = st.executeQuery("SELECT * FROM matieres ORDER BY id DESC");

            while (rs.next()) list.add(map(rs));

        } catch (SQLException e) {
            fail("Erreur SQL getAll(): " + e.getMessage());
        }

        return list;
    }


    /* MAPPING ResultSet → Matiere*/
    private Matiere map(ResultSet rs) throws SQLException {

        Enseignant ens = ensDao.getId(rs.getInt("enseignant_id"));

        return new Matiere(
                rs.getInt("id"),
                rs.getString("nom"),
                ens,
                ModeProjet.valueOf(rs.getString("mode_projet")),
                TypeProjet.valueOf(rs.getString("type_projet")),
                Evaluation.valueOf(rs.getString("evaluation")),
                Niveau.valueOf(rs.getString("niveau")),
                Filiere.valueOf(rs.getString("filiere"))
        );
    }
}
