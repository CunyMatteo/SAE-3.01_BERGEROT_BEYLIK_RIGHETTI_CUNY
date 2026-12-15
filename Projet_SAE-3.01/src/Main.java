import analyse.DetecteurRelation;
import analyse.IntrospecteurClasse;
import analyse.PackageImporter;
import model.Classe;
import model.Relation;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Main de test des fonctionnalites F01 (tache 1.5) et F02.
 * Charge les classes compilees d'un package, les analyse,
 * detecte leurs relations puis affiche le resultat dans la console.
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
            Map<Class<?>, Classe> classesAnalysees = new LinkedHashMap<>();
            for (var c : classes) {
                Classe classe = introspecteur.analyserClasse(c);
                classesAnalysees.put(c, classe);
                System.out.println("  - " + c.getSimpleName() + " : analysee");
            }

            System.out.println();
            System.out.println(classesAnalysees.size() + " objet(s) Classe cree(s) dans le model");

            // etape 3 : detecter les relations entre les classes analysees (F02)
            DetecteurRelation detecteur = new DetecteurRelation();
            List<Relation> relations = new ArrayList<>();
            for (var c : classes) {
                relations.addAll(detecteur.detecterRelations(c, classesAnalysees));
            }

            System.out.println();
            System.out.println(relations.size() + " relation(s) detectee(s) :");
            for (Relation r : relations) {
                System.out.println("  - " + r.getClass().getSimpleName() + " : "
                        + r.getSource().getNom() + " -> " + r.getCible().getNom());
            }
        } catch (IllegalArgumentException e) {
            // erreur sur le chemin ou le nom du package
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
