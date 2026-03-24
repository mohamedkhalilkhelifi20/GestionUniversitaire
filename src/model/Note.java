package model;

import java.math.BigDecimal;

public class Note {

    private int id;
    private Projet projet;
    private Enseignant enseignant;
    private String critere;
    private BigDecimal note;
    private String commentaire;

    public Note() {}

    public Note(int id, Projet projet, Enseignant enseignant,
                String critere, BigDecimal note, String commentaire) {
        this.id = id;
        this.projet = projet;
        this.enseignant = enseignant;
        this.critere = critere;
        this.note = note;
        this.commentaire = commentaire;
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

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public String getCritere() {
        return critere;
    }

    public void setCritere(String critere) {
        this.critere = critere;
    }

    public BigDecimal getNote() {
        return note;
    }

    public void setNote(BigDecimal note) {
        this.note = note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}
