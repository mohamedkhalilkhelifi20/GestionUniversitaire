package model;

import model.enums.RoleJury;

public class JuryMembre {

    private int id;
    private Soutenance soutenance;
    private Enseignant enseignant;
    private RoleJury role;

    public JuryMembre() {}

    public JuryMembre(int id, Soutenance soutenance,
                      Enseignant enseignant, RoleJury role) {
        this.id = id;
        this.soutenance = soutenance;
        this.enseignant = enseignant;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Soutenance getSoutenance() {
        return soutenance;
    }

    public void setSoutenance(Soutenance soutenance) {
        this.soutenance = soutenance;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public RoleJury getRole() {
        return role;
    }

    public void setRole(RoleJury role) {
        this.role = role;
    }
}
