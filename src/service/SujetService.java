package service;

import dao.MatiereDAO;
import dao.SujetDAO;
import dao.ProjetDAO;
import model.Enseignant;
import model.Sujet;
import model.User;
import model.enums.StatutSujet;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SujetService {

    private final SujetDAO sujetDAO = new SujetDAO();
    private final MatiereDAO matiereDAO = new MatiereDAO();
    private final ProjetDAO projetDAO = new ProjetDAO();

    private String lastError;
    public String getLastError() { return lastError; }
    private boolean failService(String msg) {
        lastError = msg;
        System.out.println("[SUJET SERVICE] " + msg);
        return false;
    }

    // CREATE / UPDATE / DELETE

    public boolean createSujet(Sujet s) {
        s.setStatut(StatutSujet.BROUILLON);
        if (sujetDAO.insert(s)) return true;
        return failService(sujetDAO.getLastError());
    }

    public boolean updateByStudent(Sujet s) {
        Sujet existingSujet = sujetDAO.getById(s.getId());
        if (existingSujet == null) return failService("Sujet introuvable.");
        if (existingSujet.getStatut() != StatutSujet.BROUILLON)
            return failService("Impossible de modifier : sujet non BROUILLON.");
        if (s.getCreateur().getId() != existingSujet.getCreateur().getId())
            return failService("Vous n'êtes pas le créateur du sujet.");

        if (sujetDAO.update(s)) return true;
        return failService(sujetDAO.getLastError());
    }

    public boolean deleteSujetEtudiant(int sujetId, int etudiantId) {
        Sujet s = sujetDAO.getById(sujetId);
        if (s == null) return failService("Sujet introuvable.");
        if (s.getStatut() != StatutSujet.BROUILLON)
            return failService("Seul un BROUILLON peut être supprimé.");
        if (s.getCreateur().getId() != etudiantId)
            return failService("Vous n'êtes pas le créateur du sujet.");
        if (sujetDAO.delete(sujetId)) return true;
        return failService(sujetDAO.getLastError());
    }

    // GETTERS

    public Sujet getById(int id) { return sujetDAO.getById(id); }

    public List<Sujet> getAllForStudent(User etu) {
        return sujetDAO.getByStudent(etu.getId()).stream()
                .sorted(Comparator.comparing((Sujet s) -> statutRank(s.getStatut()))
                        .thenComparing(Sujet::getDateCreation).reversed())
                .collect(Collectors.toList());
    }

    public List<Sujet> getAllForEnseignant(int enseignantId) {
        return sujetDAO.getByEnseignant(enseignantId).stream()
                .sorted(Comparator.comparing(Sujet::getDateCreation).reversed())
                .collect(Collectors.toList());
    }

    // ACCEPT / REFUSE

    public boolean acceptSujet(int sujetId, int userId) {

        Sujet s = sujetDAO.getById(sujetId);
        if (s == null) return failService("Sujet introuvable.");

        Enseignant encadrant = s.getMatiere().getEnseignant();
        if (encadrant == null)
            return failService("Matière sans encadrant.");


        if (s.getStatut() != StatutSujet.BROUILLON)
            return failService("Seul un BROUILLON peut être accepté.");

        if (sujetDAO.updateStatut(sujetId, StatutSujet.PUBLIE)) {

            boolean created = projetDAO.createProjectFromSujet(
                    s,
                    encadrant.getId()
            );

            if (created) return true;

            sujetDAO.updateStatut(sujetId, StatutSujet.BROUILLON);
            return failService("Création du projet échouée.");
        }

        return failService("Erreur mise à jour statut.");
    }

    public boolean refuseSujet(int sujetId) {
        Sujet s = sujetDAO.getById(sujetId);
        if (s == null) return failService("Sujet introuvable.");
        if (s.getStatut() != StatutSujet.BROUILLON)
            return failService("Seul un BROUILLON peut être refusé.");
        if (sujetDAO.updateStatut(sujetId, StatutSujet.REFUSE)) return true;
        return failService(sujetDAO.getLastError());
    }

    // UTIL
    private int statutRank(StatutSujet statut) {
        return switch (statut) {
            case BROUILLON -> 0;
            case PUBLIE -> 1;
            case REFUSE -> 2;
        };
    }
}
