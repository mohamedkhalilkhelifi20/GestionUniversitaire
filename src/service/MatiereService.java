package service;

import dao.MatiereDAO;
import model.Etudiant;
import model.Matiere;
import model.User;
import model.enums.ModeProjet; // Import nécessaire
import model.enums.RoleUser;

import java.util.List;
import java.util.stream.Collectors; // Import nécessaire

public class MatiereService {

    private final MatiereDAO dao = new MatiereDAO();

    public List<Matiere> getRelevantMatieres(User user) {
        if (user.getRole() == RoleUser.ENSEIGNANT) {
            return getForEnseignantCreation(user.getId());
        } else if (user.getRole() == RoleUser.ETUDIANT) {
            if (user instanceof Etudiant e) {
                return getForEtudiant(e.getFiliere().name(), e.getNiveau().name());
            } else {
                return List.of();
            }
        } else {
            return getAll();
        }
    }

    public List<Matiere> getForEnseignantCreation(int enseignantId) {

        // Récupérer toutes les matières de l'enseignant
        List<Matiere> toutesLesMatieres = dao.getByEnseignant(enseignantId);

        // Filtrer les matières  pour ne garder que MIXED et PROF_ONLY
        return toutesLesMatieres.stream()
                .filter(m ->
                        m.getModeProjet() == ModeProjet.MIXED ||
                                m.getModeProjet() == ModeProjet.PROF_ONLY
                )
                .collect(Collectors.toList());
    }

    // Méthodes existantes
    public List<Matiere> getByEnseignant(int enseignantId) {
        return dao.getByEnseignant(enseignantId);
    }

    public Matiere getById(int id) {
        return dao.getById(id);
    }

    public List<Matiere> getForEtudiant(String filiere, String niveau) {
        return dao.getForEtudiant(filiere, niveau);
    }

    public List<Matiere> getAll() {
        return dao.getAll();
    }

    public boolean create(Matiere m) {
        return dao.insert(m);
    }

    public boolean update(Matiere m) {
        return dao.update(m);
    }

    public boolean delete(int id) {
        return dao.delete(id);
    }

}
