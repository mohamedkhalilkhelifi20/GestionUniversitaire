package service;

import dao.UserDAO;
import model.User;

public class UserService {

    private final UserDAO userDAO = new UserDAO();
    private String lastError;

    public String getLastError() {
        return lastError;
    }

    private boolean fail(String msg) {
        lastError = msg;
        return false;
    }

    /* UPDATE PROFILE */
    public boolean updateProfile(User updatedUser) {
        if (updatedUser == null)
            return fail("Utilisateur invalide.");

        boolean ok = userDAO.update(updatedUser);
        if (!ok)
            return fail(userDAO.getLastError());

        return true;
    }
}
