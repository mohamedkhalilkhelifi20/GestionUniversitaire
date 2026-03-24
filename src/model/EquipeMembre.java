package model;

public class EquipeMembre {

    private Equipe equipe;
    private Etudiant etudiant;


    public EquipeMembre() {}

    public EquipeMembre(Equipe equipe, Etudiant etudiant) {
        this.equipe = equipe;
        this.etudiant = etudiant;
    }

    public Equipe getEquipe() {
        return equipe;
    }

    public void setEquipe(Equipe equipe) {
        this.equipe = equipe;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }


}
