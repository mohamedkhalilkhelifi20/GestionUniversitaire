package model;

import java.time.LocalDateTime;

public class Livrable {

    private int id;
    private Projet projet;
    private String type;
    private String fichier;
    private String version;
    private LocalDateTime dateDepot;
    private String commentaireEncadrant;
    private boolean valide;

    public Livrable() {}

    public Livrable(int id, Projet projet, String type, String fichier,
                    String version, LocalDateTime dateDepot,
                    String commentaireEncadrant, boolean valide) {
        this.id = id;
        this.projet = projet;
        this.type = type;
        this.fichier = fichier;
        this.version = version;
        this.dateDepot = dateDepot;
        this.commentaireEncadrant = commentaireEncadrant;
        this.valide = valide;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFichier() {
        return fichier;
    }

    public void setFichier(String fichier) {
        this.fichier = fichier;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public LocalDateTime getDateDepot() {
        return dateDepot;
    }

    public void setDateDepot(LocalDateTime dateDepot) {
        this.dateDepot = dateDepot;
    }

    public String getCommentaireEncadrant() {
        return commentaireEncadrant;
    }

    public void setCommentaireEncadrant(String commentaireEncadrant) {
        this.commentaireEncadrant = commentaireEncadrant;
    }

    public boolean isValide() {
        return valide;
    }

    public void setValide(boolean valide) {
        this.valide = valide;
    }
}
