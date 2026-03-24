package model;

import model.enums.StatutTache;

import java.time.LocalDate;

public class Tache {

    private int id;
    private Projet projet;
    private String titre;
    private String description;
    private Etudiant assigneA;
    private StatutTache statut;
    private int progression;
    private LocalDate dateDebut;
    private LocalDate dateFinPrevue;
    private LocalDate dateFinReelle;

    public Tache() {}

    public Tache(int id, Projet projet, String titre, String description,
                 Etudiant assigneA, StatutTache statut, int progression,
                 LocalDate dateDebut, LocalDate dateFinPrevue, LocalDate dateFinReelle) {
        this.id = id;
        this.projet = projet;
        this.titre = titre;
        this.description = description;
        this.assigneA = assigneA;
        this.statut = statut;
        this.progression = progression;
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

    public Projet getProjet() {
        return projet;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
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

    public Etudiant getAssigneA() {
        return assigneA;
    }

    public void setAssigneA(Etudiant assigneA) {
        this.assigneA = assigneA;
    }

    public StatutTache getStatut() {
        return statut;
    }

    public void setStatut(StatutTache statut) {
        this.statut = statut;
    }

    public int getProgression() {
        return progression;
    }

    public void setProgression(int progression) {
        this.progression = progression;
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
