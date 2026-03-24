package service;

import dao.ProjetDAO;
import model.*;
import model.enums.StatutProjet;

import java.util.List;

public class ProjetService {

    private final ProjetDAO projetDAO = new ProjetDAO();

    /*  PROJETS POUR ENSEIGNANT */
    public List<Projet> getByEncadrant(int enseignantId) {
        return projetDAO.getByEncadrant(enseignantId);
    }

    /*PROJETS VISIBLES PAR ÉTUDIANT */
    public List<Projet> getByStudent(User user) {

        if (!(user instanceof Etudiant e)) return List.of();
        if (e.getNiveau() == null || e.getFiliere() == null) return List.of();

        return projetDAO.getForEtudiant(e.getNiveau(), e.getFiliere());
    }

    /*  TOUS LES PROJETS*/
    public List<Projet> getAll() {
        return projetDAO.getAll();
    }

    /* CRÉATION DE PROJET */
    public boolean createFromSujet(Sujet sujet, int enseignantId) {

        if (sujet == null || sujet.getMatiere() == null) return false;

        return projetDAO.createProjectFromSujet(sujet, enseignantId);
    }
}
