package database;

import schema.*;

public class DBInitializer {

    public static void initialize() {

        System.out.println("=== Initialisation de la BD ===");

        UserSchema.create();
        EtudiantSchema.create();
        EnseignantSchema.create();

        MatiereSchema.create();
        SujetSchema.create();
        ProjetSchema.create();

        EquipeSchema.create();
        EquipeMembreSchema.create();

        TacheSchema.create();
        LivrableSchema.create();

        SoutenanceSchema.create();
        JurySchema.create();
        NoteSchema.create();

        enseignant_filieresSchema.create();
        enseignant_niveauxSchema.create();

        System.out.println("=== BD initialisée avec succès ===");
    }
}
