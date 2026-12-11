import analyse.IntrospecteurClasse;
import analyse.PackageImporter;
import model.Classe;

import java.util.ArrayList;
import java.util.List;

/**
 * Main de test de la fonctionnalite F01 (tache 1.5).
 * Charge les classes compilees d'un package, les analyse
 * puis affiche le resultat dans la console.
 *
 * Utilisation : java Main [cheminDossierClasses] [nomPackage]
 * Sans arguments, on analyse le package "model" dans le dossier "out".
 */
public class Main {

    public static void main(String[] args) {
        // valeurs par defaut si aucun argument n'est donne
        String chemin = "out";
        String nomPackage = "model";

        if (args.length == 2) {
            chemin = args[0];
            nomPackage = args[1];
        }

        System.out.println("Dossier analyse : " + chemin);
        System.out.println("Package analyse : " + nomPackage);
        System.out.println();

        try {
            // etape 1 : charger les classes du package (taches 1.1 et 1.2)
            PackageImporter importer = new PackageImporter();
            var classes = importer.chargerClasses(chemin, nomPackage);
            System.out.println(classes.size() + " classe(s) chargee(s) :");

            // etape 2 : analyser chaque classe et remplir le model (taches 1.3 et 1.4)
            IntrospecteurClasse introspecteur = new IntrospecteurClasse();
            List<Classe> classesAnalysees = new ArrayList<>();
            for (var c : classes) {
                Classe classe = introspecteur.analyserClasse(c);
                classesAnalysees.add(classe);
                System.out.println("  - " + c.getSimpleName() + " : analysee");
            }

            System.out.println();
            System.out.println(classesAnalysees.size() + " objet(s) Classe cree(s) dans le model");
        } catch (IllegalArgumentException e) {
            // erreur sur le chemin ou le nom du package
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
