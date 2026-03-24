package dao.auth;

import dao.UserDAO;
import model.User;
import model.enums.RoleUser;
import utils.PasswordUtils;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();


    public boolean registre(String nom, String prenom, String email,String plainPassword, RoleUser role ){
        if (userDAO.getByEmail(email) != null) {
            System.err.println("Email déjà utilisé.");
            return false;
        }

        User u = new User(0,nom,prenom,email,"",role,true);

        boolean ok = userDAO.insert(u, plainPassword);

        if (!ok) {
            System.err.println("Erreur registre : " + userDAO.getLastError());
        }

        return ok;

    }

    public User login(String email, String plainPassword){
        User user = userDAO.getByEmail(email);
        if (user == null) {
            System.err.println("Aucun utilisateur trouvé.");
            return null;
        }
        if (!PasswordUtils.checkPassword(plainPassword, user.getPasswordHash())) {
            System.err.println("Mot de passe incorrect.");
            return null;
        }

        if (!user.isActif()) {
            System.err.println("Compte désactivé.");
            return null;
        }

        return user;

    }
}
