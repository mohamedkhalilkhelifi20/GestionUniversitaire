package dao;

import model.Sujet;
import model.User;
import model.enums.OrigineSujet;
import model.enums.RoleUser;
import model.enums.StatutSujet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SujetDAO {
    private final Connection cnx = SingletonConnection.getInstance();

    private String lastError;
    public String getLastError() { return lastError; }
    private boolean fail(String msg){
        lastError = msg;
        System.err.println("[SUJET DAO ERROR] " + msg);
        return false;
    }

    private final MatiereDAO matiereDAO = new MatiereDAO();
    private final UserDAO userDAO = new UserDAO();
    private final EtudiantDAO etudiantDAO = new EtudiantDAO();
    private final EnseignantDAO enseignantDAO = new EnseignantDAO();

    // CRUD

    public boolean insert(Sujet s) {
        String sql = """
            INSERT INTO sujets (matiere_id, titre, description, origine, statut, createur_id, date_creation)
            VALUES (?, ?, ?, ?, ?, ?, NOW())
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, s.getMatiere().getId());
            ps.setString(2, s.getTitre());
            ps.setString(3, s.getDescription());
            ps.setString(4, s.getOrigine().name());
            ps.setString(5, s.getStatut().name());
            ps.setInt(6, s.getCreateur().getId());

            if(ps.executeUpdate() > 0){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()) s.setId(rs.getInt(1));
                return true;
            }

        } catch (SQLException e) {
            return fail("Erreur SQL Insert Sujet: " + e.getMessage());
        }
        return fail("Échec insertion sujet.");
    }

    public boolean update(Sujet s) {
        String sql = """
            UPDATE sujets
            SET titre=?, description=?, matiere_id=?, origine=?
            WHERE id=? 
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, s.getTitre());
            ps.setString(2, s.getDescription());
            ps.setInt(3, s.getMatiere().getId());
            ps.setString(4, s.getOrigine().name());
            ps.setInt(5, s.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return fail("Erreur SQL Update Sujet: " + e.getMessage());
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM sujets WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1,id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return fail("Erreur SQL Delete Sujet: " + e.getMessage());
        }
    }

    //GETTERS

    public Sujet getById(int id) {
        String sql = "SELECT * FROM sujets WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) {
            fail("Erreur SQL getById Sujet: " + e.getMessage());
        }
        return null;
    }

    public List<Sujet> getAll() {
        List<Sujet> list = new ArrayList<>();
        String sql = "SELECT * FROM sujets ORDER BY date_creation DESC";
        try (Statement st = cnx.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Sujet s = map(rs);
                if (s != null) list.add(s);
            }
        } catch (SQLException e) {
            fail("Erreur SQL getAll Sujet: " + e.getMessage());
        }
        return list;
    }

    public List<Sujet> getByStudent(int etudiantId) {
        List<Sujet> list = new ArrayList<>();
        String sql = """
            SELECT * FROM sujets 
            WHERE createur_id = ? OR statut = 'PUBLIE'
            ORDER BY date_creation DESC
        """;
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, etudiantId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Sujet s = map(rs);
                if (s != null) list.add(s);
            }
        } catch (SQLException e) {
            fail("Erreur SQL getByStudent Sujet: " + e.getMessage());
        }
        return list;
    }

    public List<Sujet> getByEnseignant(int enseignantId) {
        List<Sujet> list = new ArrayList<>();
        String sql = """
            SELECT s.* FROM sujets s
            JOIN matieres m ON s.matiere_id = m.id
            WHERE m.enseignant_id = ?
            ORDER BY s.date_creation DESC
        """;
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, enseignantId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Sujet s = map(rs);
                if (s != null) list.add(s);
            }
        } catch (SQLException e) {
            fail("Erreur SQL getByEnseignant Sujet: " + e.getMessage());
        }
        return list;
    }

    public boolean updateStatut(int sujetId, StatutSujet nouveauStatut) {
        String sql = "UPDATE sujets SET statut=? WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, nouveauStatut.name());
            ps.setInt(2, sujetId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            return fail("Erreur SQL Update Statut: " + e.getMessage());
        }
    }

    // ---------------- MAPPING ----------------

    private Sujet map(ResultSet rs) throws SQLException {
        int createurId = rs.getInt("createur_id");
        int matiereId = rs.getInt("matiere_id");

        User u = userDAO.getById(createurId);
        if (u == null) return null;

        if (u.getRole() == RoleUser.ETUDIANT) u = etudiantDAO.getById(createurId);
        else if (u.getRole() == RoleUser.ENSEIGNANT) u = enseignantDAO.getId(createurId);

        return new Sujet(
                rs.getInt("id"),
                matiereDAO.getById(matiereId),
                rs.getString("titre"),
                rs.getString("description"),
                OrigineSujet.valueOf(rs.getString("origine")),
                u,
                StatutSujet.valueOf(rs.getString("statut")),
                rs.getTimestamp("date_creation").toLocalDateTime()
        );
    }
}
