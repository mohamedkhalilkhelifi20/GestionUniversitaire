package model;

import model.enums.*;

public class Matiere {
    private int id;
    private String nom;
    private Enseignant enseignant;
    private ModeProjet modeProjet;
    private TypeProjet typeProjet;
    private Evaluation evaluation;
    private Niveau niveau;
    private Filiere filiere;


    public Matiere(int id, String nom, Enseignant enseignant,
                   ModeProjet mode, TypeProjet type, Evaluation eval,
                   Niveau niveau, Filiere filiere) {
        this.id = id;
        this.nom = nom;
        this.enseignant = enseignant;
        this.modeProjet = mode;
        this.typeProjet = type;
        this.evaluation = eval;
        this.niveau = niveau;
        this.filiere = filiere;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public ModeProjet getModeProjet() {
        return modeProjet;
    }

    public void setModeProjet(ModeProjet modeProjet) {
        this.modeProjet = modeProjet;
    }

    public TypeProjet getTypeProjet() {
        return typeProjet;
    }

    public void setTypeProjet(TypeProjet typeProjet) {
        this.typeProjet = typeProjet;
    }

    public Evaluation getEvaluation() {
        return evaluation;
    }

    public void setEvaluation(Evaluation evaluation) {
        this.evaluation = evaluation;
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
