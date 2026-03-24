package dao;

import model.Etudiant;
import model.enums.Filiere;
import model.enums.Niveau;
import model.enums.RoleUser;
import utils.Validator;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {

    private final UserDAO userDAO = new UserDAO();
    private final Connection cnx = SingletonConnection.getInstance();

    private String lastError;
    public String getLastError() { return lastError; }
    private boolean fail(String msg) { lastError = msg; return false; }

    // INSERT
    public boolean insert(Etudiant e, String plainPassword) {

        // VALIDATIONS
        if (!Validator.isNotEmpty(e.getMatricule()))
            return fail("Matricule obligatoire.");

        if (e.getNiveau() == null)
            return fail("Niveau obligatoire.");

        if (e.getFiliere() == null)
            return fail("Filière obligatoire.");

        // 1) Inserer dans users
        if (!userDAO.insert(e, plainPassword))
            return fail(userDAO.getLastError());

        // 2) Inserer dans etudiants
        String sql = """
            INSERT INTO etudiants (user_id, matricule, niveau, filiere)
            VALUES (?, ?, ?, ?)
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, e.getId());
            ps.setString(2, e.getMatricule());
            ps.setString(3, e.getNiveau().name());
            ps.setString(4, e.getFiliere().name());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            return fail("Erreur SQL : " + ex.getMessage());
        }
    }

    // GET BY ID
    public Etudiant getById(int id) {

        String sql = """
            SELECT u.*, e.matricule, e.niveau, e.filiere
            FROM users u
            JOIN etudiants e ON u.id = e.user_id
            WHERE u.id = ?
        """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return map(rs);

        } catch (SQLException ex) {
            fail("Erreur SQL : " + ex.getMessage());
        }
        return null;
    }
    // DELETE
    public boolean delete(int id) {

        // delete table etudiants
        try (PreparedStatement ps = cnx.prepareStatement("DELETE FROM etudiants WHERE user_id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            return fail("Erreur SQL : " + ex.getMessage());
        }

        // delete user
        return userDAO.delete(id);
    }

    // MAPPING

    private Etudiant map(ResultSet rs) throws SQLException {
        return new Etudiant(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getString("email"),
                rs.getString("password_hash"),
                RoleUser.ETUDIANT,
                rs.getBoolean("actif"),
                rs.getString("matricule"),
                Niveau.valueOf(rs.getString("niveau")),
                Filiere.valueOf(rs.getString("filiere"))
        );
    }
}
