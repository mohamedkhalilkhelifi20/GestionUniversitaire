package model;


import model.enums.Filiere;
import model.enums.Niveau;
import model.enums.RoleUser;

public class Etudiant extends User{

    private String matricule;
    private Niveau niveau;
    private Filiere filiere;

    public Etudiant(int id, String nom, String prenom, String email, String passwordHash, RoleUser role, boolean actif, String matricule, Niveau niveau, Filiere filiere) {
        super(id,nom, prenom, email, passwordHash, role, actif);
        this.matricule = matricule;
        this.niveau = niveau;
        this.filiere = filiere;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public Niveau getNiveau() {
        return niveau;
    }

    public void setNiveau(Niveau niveau) {
        this.niveau = niveau;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }
}
