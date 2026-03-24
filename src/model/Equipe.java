package model;

public class Equipe {

    private int id;
    private Projet projet;
    private String nomEquipe;
    private int tailleMin;
    private int tailleMax;

    public Equipe() {}

    public Equipe(int id, Projet projet, String nomEquipe, int tailleMin, int tailleMax) {
        this.id = id;
        this.projet = projet;
        this.nomEquipe = nomEquipe;
        this.tailleMin = tailleMin;
        this.tailleMax = tailleMax;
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

    public String getNomEquipe() {
        return nomEquipe;
    }

    public void setNomEquipe(String nomEquipe) {
        this.nomEquipe = nomEquipe;
    }

    public int getTailleMin() {
        return tailleMin;
    }

    public void setTailleMin(int tailleMin) {
        this.tailleMin = tailleMin;
    }

    public int getTailleMax() {
        return tailleMax;
    }

    public void setTailleMax(int tailleMax) {
        this.tailleMax = tailleMax;
    }
}
