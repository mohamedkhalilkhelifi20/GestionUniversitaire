package model;


import model.enums.OrigineSujet;
import model.enums.StatutSujet;

import java.time.LocalDateTime;

public class Sujet {

    private int id;
    private Matiere matiere;
    private String titre;
    private String description;
    private OrigineSujet origine;
    private User createur;
    private StatutSujet statut;
    private LocalDateTime dateCreation;

    public Sujet() {}

    public Sujet(int id, Matiere matiere, String titre, String description,
                 OrigineSujet origine, User createur,
                 StatutSujet statut, LocalDateTime dateCreation) {
        this.id = id;
        this.matiere = matiere;
        this.titre = titre;
        this.description = description;
        this.origine = origine;
        this.createur = createur;
        this.statut = statut;
        this.dateCreation = dateCreation;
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

    public OrigineSujet getOrigine() {
        return origine;
    }

    public void setOrigine(OrigineSujet origine) {
        this.origine = origine;
    }

    public User getCreateur() {
        return createur;
    }

    public void setCreateur(User createur) {
        this.createur = createur;
    }

    public StatutSujet getStatut() {
        return statut;
    }

    public void setStatut(StatutSujet statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
}
