package dao;

import model.*;
import model.enums.Filiere;
import model.enums.Niveau;
import model.enums.StatutProjet;
import model.enums.TypeProjet;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProjetDAO {

    private final Connection cnx = SingletonConnection.getInstance();

    private final MatiereDAO matiereDAO = new MatiereDAO();
    private final SujetDAO sujetDAO = new SujetDAO();
    private final EnseignantDAO enseignantDAO = new EnseignantDAO();

    /* CREATE PROJECT FROM SUJET */
    public boolean createProjectFromSujet(Sujet s, int enseignantId) {

        if (s == null || s.getMatiere() == null) return false;

        String sql = """
        INSERT INTO projets
        (matiere_id, sujet_id, encadrant_id,
         titre, description, type_projet,
         statut, progression_globale, date_debut)
        VALUES (?, ?, ?, ?, ?, ?, ?, 0, CURRENT_DATE)
    """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, s.getMatiere().getId());
            ps.setInt(2, s.getId());
            ps.setInt(3, enseignantId);
            ps.setString(4, s.getTitre());
            ps.setString(5, s.getDescription());
            ps.setString(6, s.getMatiere().getTypeProjet().name());
            ps.setString(7, StatutProjet.EN_COURS.name());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[PROJET DAO] " + e.getMessage());
            return false;
        }
    }


    /* GET BY ENCADRANT (ENSEIGNANT) */
    public List<Projet> getByEncadrant(int enseignantId) {

        String sql = """
            SELECT * FROM projets
            WHERE encadrant_id = ?
            ORDER BY date_debut DESC
        """;

        List<Projet> list = new ArrayList<>();

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, enseignantId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Projet p = map(rs);
                if (p != null) list.add(p);
            }

        } catch (SQLException e) {
            System.err.println("[PROJET DAO] getByEncadrant: " + e.getMessage());
        }

        return list;
    }

    /* GET FOR ETUDIANT (FILIERE + NIVEAU)*/
    public List<Projet> getForEtudiant(Niveau niveau, Filiere filiere) {

        String sql = """
            SELECT p.*
            FROM projets p
            JOIN matieres m ON p.matiere_id = m.id
            WHERE p.statut = 'EN_COURS'
              AND m.niveau = ?
              AND m.filiere = ?
            ORDER BY p.date_debut DESC
        """;

        List<Projet> list = new ArrayList<>();

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, niveau.name());
            ps.setString(2, filiere.name());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Projet p = map(rs);
                if (p != null) list.add(p);
            }

        } catch (SQLException e) {
            System.err.println("[PROJET DAO] getForEtudiant: " + e.getMessage());
        }

        return list;
    }

    /* GET ALL*/
    public List<Projet> getAll() {

        List<Projet> list = new ArrayList<>();

        try (Statement st = cnx.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT * FROM projets ORDER BY date_debut DESC");

            while (rs.next()) {
                Projet p = map(rs);
                if (p != null) list.add(p);
            }

        } catch (SQLException e) {
            System.err.println("[PROJET DAO] getAll: " + e.getMessage());
        }

        return list;
    }

    /* MAP RESULTSET → PROJET*/
    private Projet map(ResultSet rs) {
        try {

            Enseignant encadrant = enseignantDAO.getId(rs.getInt("encadrant_id"));

            return new Projet(
                    rs.getInt("id"),
                    matiereDAO.getById(rs.getInt("matiere_id")),
                    sujetDAO.getById(rs.getInt("sujet_id")),
                    encadrant,
                    rs.getString("titre"),
                    rs.getString("description"),
                    TypeProjet.valueOf(rs.getString("type_projet")),
                    StatutProjet.valueOf(rs.getString("statut")),
                    rs.getInt("progression_globale"),
                    toLocalDate(rs.getDate("date_debut")),
                    toLocalDate(rs.getDate("date_fin_prevue")),
                    toLocalDate(rs.getDate("date_fin_reelle"))
            );

        } catch (Exception e) {
            System.err.println("[PROJET DAO] Mapping error: " + e.getMessage());
            return null;
        }
    }

    private LocalDate toLocalDate(Date d) {
        return d != null ? d.toLocalDate() : null;
    }
}
