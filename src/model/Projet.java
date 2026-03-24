package model;

import model.enums.StatutProjet;
import model.enums.TypeProjet;

import java.time.LocalDate;

public class Projet {

    private int id;
    private Matiere matiere;
    private Sujet sujet;
    private Enseignant encadrant;
    private String titre;
    private String description;
    private TypeProjet typeProjet;
    private StatutProjet statutProjet;
    private int progressionGlobale;
    private LocalDate dateDebut;
    private LocalDate dateFinPrevue;
    private LocalDate dateFinReelle;

    public Projet() {}

    public Projet(int id, Matiere matiere, Sujet sujet, Enseignant encadrant,
                  String titre, String description,
                  TypeProjet typeProjet, StatutProjet statutProjet,
                  int progressionGlobale,
                  LocalDate dateDebut, LocalDate dateFinPrevue, LocalDate dateFinReelle) {
        this.id = id;
        this.matiere = matiere;
        this.sujet = sujet;
        this.encadrant = encadrant;
        this.titre = titre;
        this.description = description;
        this.typeProjet = typeProjet;
        this.statutProjet = statutProjet;
        this.progressionGlobale = progressionGlobale;
        this.dateDebut = dateDebut;
        this.dateFinPrevue = dateFinPrevue;
        this.dateFinReelle = dateFinReelle;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Matiere getMatiere() {
        return matiere;
    }

    public void setMatiere(Matiere matiere) {
        this.matiere = matiere;
    }

    public Sujet getSujet() {
        return sujet;
    }

    public void setSujet(Sujet sujet) {
        this.sujet = sujet;
    }

    public Enseignant getEncadrant() {
        return encadrant;
    }

    public void setEncadrant(Enseignant encadrant) {
        this.encadrant = encadrant;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TypeProjet getTypeProjet() {
        return typeProjet;
    }

    public void setTypeProjet(TypeProjet typeProjet) {
        this.typeProjet = typeProjet;
    }

    public StatutProjet getStatutProjet() {
        return statutProjet;
    }

    public void setStatutProjet(StatutProjet statutProjet) {
        this.statutProjet = statutProjet;
    }

    public int getProgressionGlobale() {
        return progressionGlobale;
    }

    public void setProgressionGlobale(int progressionGlobale) {
        this.progressionGlobale = progressionGlobale;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public LocalDate getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(LocalDate dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }
}
