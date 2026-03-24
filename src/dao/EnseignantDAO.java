package dao;

import model.Enseignant;
import model.enums.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnseignantDAO {

    private final Connection cnx = SingletonConnection.getInstance();
    private final UserDAO userDAO = new UserDAO();

    private String lastError;
    public String getLastError() { return lastError; }
    private boolean fail(String msg) { lastError = msg; return false; }

    // INSERT ENSEIGNANT + NIVEAUX + FILIERES
    public boolean insert(Enseignant ens, String plainPassword) {

        // 1) INSERT USER
        if (!userDAO.insert(ens, plainPassword)) {
            return fail(userDAO.getLastError());
        }

        // L’enseignant hérite de l’id user
        int userId = ens.getId();

        // 2) INSERT ENSEIGNANT
        String sql = """
            INSERT INTO enseignants (user_id, grade, specialite)
            VALUES (?, ?, ?)
        """;

        int enseignantId;

        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, userId);
            ps.setString(2, ens.getGrade().name());
            ps.setString(3, ens.getSpecialite().name());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            enseignantId = rs.next() ? rs.getInt(1) : -1;

        } catch (SQLException e) {
            return fail("Erreur SQL INSERT enseignant : " + e.getMessage());
        }

        if (enseignantId <= 0)
            return fail("Impossible de récupérer l'ID enseignant.");

        // 3) MISE À JOUR DE L’OBJET
        ens.setId(enseignantId);

        // 4) INSERT NIVEAUX + FILIERES
        if (!insertNiveaux(ens) || !insertFilieres(ens))
            return false;

        return true;
    }

    // DELETE
    public boolean delete(int id) {

        clearAssignments(id);

        try (PreparedStatement ps = cnx.prepareStatement(
                "DELETE FROM enseignants WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            return fail("Erreur suppression enseignant : " + e.getMessage());
        }

        return userDAO.delete(id);
    }


    // GET BY ID

    public Enseignant getId(int userId) {

        String sql = """
        SELECT u.*, e.id AS ens_id, e.grade, e.specialite
        FROM users u
        JOIN enseignants e ON e.user_id = u.id
        WHERE u.id = ?
    """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.err.println("ERREUR DE LIAISON: Aucun enseignant trouvé pour user_id = " + userId + " dans la table 'enseignants'.");
                return null;
            }
            Enseignant ens;
            try {
                ens = map(rs);

            } catch (IllegalArgumentException e) {
                System.err.println("ERREUR DE MAPPING ENUM (VÉRIFIEZ LES DONNÉES) : " + e.getMessage());
                return null;
            }
            ens.setNiveaux(loadNiveaux(ens.getId()));
            ens.setFilieres(loadFilieres(ens.getId()));

            return ens;

        } catch (SQLException e) {
            System.err.println("ERREUR SQL DÉTAILLÉE lors de la récupération de l'enseignant: " + e.getMessage());
            fail("Erreur SQL GET enseignant : " + e.getMessage());
            return null;
        }
    }

    // MAP RESULTSET → OBJECT
    private Enseignant map(ResultSet rs) throws SQLException {

        return new Enseignant(
                rs.getInt("ens_id"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getString("email"),
                rs.getString("password_hash"),
                RoleUser.valueOf(rs.getString("role")),
                rs.getBoolean("actif"),
                Grade.valueOf(rs.getString("grade")),
                SpecialiteEns.valueOf(rs.getString("specialite")),
                new ArrayList<>(),
                new ArrayList<>()
        );
    }


    // INSERT NIVEAUX + FILIERES
    private boolean insertNiveaux(Enseignant ens) {

        String sql = """
            INSERT INTO enseignant_niveaux (enseignant_id, niveau)
            VALUES (?, ?)
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            for (Niveau n : ens.getNiveaux()) {
                ps.setInt(1, ens.getId());
                ps.setString(2, n.name());
                ps.addBatch();
            }

            ps.executeBatch();
            return true;

        } catch (SQLException e) {
            return fail("Erreur insertion niveaux : " + e.getMessage());
        }
    }

    private boolean insertFilieres(Enseignant ens) {

        String sql = """
            INSERT INTO enseignant_filieres (enseignant_id, filiere)
            VALUES (?, ?)
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            for (Filiere f : ens.getFilieres()) {
                ps.setInt(1, ens.getId());
                ps.setString(2, f.name());
                ps.addBatch();
            }

            ps.executeBatch();
            return true;

        } catch (SQLException e) {
            return fail("Erreur insertion filières : " + e.getMessage());
        }
    }

    // LOAD NIVEAUX & FILIERES
    private List<Niveau> loadNiveaux(int id) throws SQLException {

        List<Niveau> list = new ArrayList<>();

        String sql = "SELECT niveau FROM enseignant_niveaux WHERE enseignant_id = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) list.add(Niveau.valueOf(rs.getString(1)));
        }

        return list;
    }

    private List<Filiere> loadFilieres(int id) throws SQLException {

        List<Filiere> list = new ArrayList<>();

        String sql = "SELECT filiere FROM enseignant_filieres WHERE enseignant_id = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) list.add(Filiere.valueOf(rs.getString(1)));
        }

        return list;
    }

    // CLEAR ASSIGNMENTS
    private void clearAssignments(int id) {

        try (PreparedStatement ps1 = cnx.prepareStatement(
                "DELETE FROM enseignant_niveaux WHERE enseignant_id=?"
        );
             PreparedStatement ps2 = cnx.prepareStatement(
                     "DELETE FROM enseignant_filieres WHERE enseignant_id=?"
             )) {

            ps1.setInt(1, id);
            ps2.setInt(1, id);

            ps1.executeUpdate();
            ps2.executeUpdate();

        } catch (SQLException e) {
            fail("Erreur clear assignments : " + e.getMessage());
        }
    }

}
