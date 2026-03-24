package dao;

import model.User;
import model.enums.RoleUser;
import utils.PasswordUtils;
import utils.Validator;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private final Connection cnx = SingletonConnection.getInstance();
    private String lastError;

    public String getLastError() {
        return lastError;
    }

    private void setError(String message) {
        this.lastError = message;
    }

    // INSERT
    public boolean insert(User user, String plainPassword) {

        // VALIDATIONS
        if (!Validator.isNotEmpty(user.getNom()))
            return fail("Le nom est obligatoire.");

        if (!Validator.isNotEmpty(user.getPrenom()))
            return fail("Le prénom est obligatoire.");

        if (!Validator.isValidEmail(user.getEmail()))
            return fail("Email invalide.");

        if (emailExists(user.getEmail()))
            return fail("Cet email existe déjà.");

        if (!Validator.isNotEmpty(plainPassword))
            return fail("Mot de passe obligatoire.");

        String hashedPassword = PasswordUtils.hashPassword(plainPassword);

        String sql = """
                INSERT INTO users (nom, prenom, email, password_hash, role, actif)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, user.getNom());
            ps.setString(2, user.getPrenom());
            ps.setString(3, user.getEmail());
            ps.setString(4, hashedPassword);
            ps.setString(5, user.getRole().name());
            ps.setBoolean(6, user.isActif());

            int rows = ps.executeUpdate();
            if (rows == 0)
                return fail("Aucune ligne insérée.");

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next())
                user.setId(rs.getInt(1));

            return true;

        } catch (SQLException e) {
            return fail("Erreur SQL : " + e.getMessage());
        }
    }

    // EMAIL EXISTS
    public boolean emailExists(String email) {
        String sql = "SELECT 1 FROM users WHERE email = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, email);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            setError("Erreur SQL : " + e.getMessage());
            return false;
        }
    }

    //  GET BY EMAIL
    public User getByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return mapToUser(rs);

        } catch (SQLException e) {
            setError("Erreur SQL : " + e.getMessage());
        }
        return null;
    }

    // GET ALL
    public List<User> getAll() {
        List<User> list = new ArrayList<>();

        String sql = "SELECT * FROM users ORDER BY id DESC";

        try (Statement stmt = cnx.createStatement()) {

            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next())
                list.add(mapToUser(rs));

        } catch (SQLException e) {
            setError("Erreur SQL : " + e.getMessage());
        }

        return list;
    }

    // GET BY ID
    public User getById(int id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return mapToUser(rs);

        } catch (SQLException e) {
            setError("Erreur SQL : " + e.getMessage());
        }

        return null;
    }

    // UPDATE
    public boolean update(User newUser) {

        User old = getById(newUser.getId());
        if (old == null)
            return fail("Utilisateur introuvable.");

        String finalNom = Validator.isNotEmpty(newUser.getNom()) ? newUser.getNom() : old.getNom();
        String finalPrenom = Validator.isNotEmpty(newUser.getPrenom()) ? newUser.getPrenom() : old.getPrenom();
        String finalEmail = Validator.isNotEmpty(newUser.getEmail()) ? newUser.getEmail() : old.getEmail();
        boolean finalActif = newUser.isActif();
        RoleUser finalRole = old.getRole();
        String finalPassword = old.getPasswordHash();

        if (!Validator.isValidEmail(finalEmail))
            return fail("Email invalide.");

        if (!old.getEmail().equals(finalEmail) && emailExists(finalEmail))
            return fail("Cet email existe déjà.");

        String sql = """
                UPDATE users SET
                    nom = ?, prenom = ?, email = ?, password_hash = ?,
                    role = ?, actif = ?
                WHERE id = ?
                """;

        try (PreparedStatement ps = cnx.prepareStatement(sql)) {

            ps.setString(1, finalNom);
            ps.setString(2, finalPrenom);
            ps.setString(3, finalEmail);
            ps.setString(4, finalPassword);
            ps.setString(5, finalRole.name());
            ps.setBoolean(6, finalActif);
            ps.setInt(7, newUser.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return fail("Erreur SQL : " + e.getMessage());
        }
    }

    // DELETE
    public boolean delete(int id) {

        if (getById(id) == null)
            return fail("Utilisateur introuvable.");

        try (PreparedStatement ps = cnx.prepareStatement("DELETE FROM users WHERE id = ?")) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            return fail("Erreur SQL : " + e.getMessage());
        }
    }

    // MAPPING
    private User mapToUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getString("email"),
                rs.getString("password_hash"),
                RoleUser.valueOf(rs.getString("role")),
                rs.getBoolean("actif")
        );
    }


    // UTILITAIRE
    private boolean fail(String msg) {
        setError(msg);
        return false;
    }
}
