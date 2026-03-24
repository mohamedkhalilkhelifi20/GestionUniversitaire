package model;

import model.enums.*;
import java.util.List;

public class Enseignant extends User {

    private Grade grade;
    private SpecialiteEns specialite;

    private List<Niveau> niveaux;      // plusieurs niveaux
    private List<Filiere> filieres;    // plusieurs filières

    public Enseignant(
            int id, String nom, String prenom, String email, String passwordHash,
            RoleUser role, boolean actif,
            Grade grade, SpecialiteEns specialite,
            List<Niveau> niveaux, List<Filiere> filieres
    )
 {

        super(id, nom, prenom, email, passwordHash, role, actif);
        this.grade = grade;
        this.specialite = specialite;
        this.niveaux = niveaux;
        this.filieres = filieres;
    }

    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) { this.grade = grade; }

    public SpecialiteEns getSpecialite() { return specialite; }
    public void setSpecialite(SpecialiteEns specialite) { this.specialite = specialite; }

    public List<Niveau> getNiveaux() { return niveaux; }
    public void setNiveaux(List<Niveau> niveaux) { this.niveaux = niveaux; }

    public List<Filiere> getFilieres() { return filieres; }
    public void setFilieres(List<Filiere> filieres) { this.filieres = filieres; }


}
