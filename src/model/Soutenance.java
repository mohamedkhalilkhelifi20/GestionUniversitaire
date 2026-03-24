package model;

import model.enums.StatutSoutenance;

import java.time.LocalDateTime;


public class Soutenance {

    private int id;
    private Projet projet;
    private LocalDateTime date;
    private String salle;
    private StatutSoutenance statut;

    public Soutenance() {}

    public Soutenance(int id, Projet projet, LocalDateTime date,
                      String salle, StatutSoutenance statut) {
        this.id = id;
        this.projet = projet;
        this.date = date;
        this.salle = salle;
        this.statut = statut;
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

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public StatutSoutenance getStatut() {
        return statut;
    }

    public void setStatut(StatutSoutenance statut) {
        this.statut = statut;
    }
}
