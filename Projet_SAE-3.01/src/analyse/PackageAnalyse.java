package analyse;

import model.Classe;
import model.Relation;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

public class PackageAnalyse {

    private IntrospecteurClasse introspecteur;
    private final List<Classe> classes = new ArrayList<>();
    private final List<Relation> relations = new ArrayList<>();

    public PackageAnalyse() {
        this.introspecteur = new IntrospecteurClasse();
    }

    public List<Classe> analyserPackage(String nomPackage) {
        List<Classe> classesAnalyse = new ArrayList<>();

        // Convertir le nom du package en chemin de dossier (ex: analyse -> analyse)
        String cheminPackage = nomPackage.replace('.', '/');

        // Recuperer la ressource correspondante dans le classpath
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL ressource = classLoader.getResource(cheminPackage);

        if (ressource == null) {
            return classesAnalyse;
        }

        // Recuperer le dossier contenant les fichiers .class
        File dossier = new File(ressource.getFile());
        File[] fichiers = dossier.listFiles();

        if (fichiers == null) {
            return classesAnalyse;
        }

        // Parcourir les fichiers du dossier
        for (File f : fichiers) {
            String nomFichier = f.getName();

            // Ignorer les sous-dossiers, les classes anonymes/internes ($) et garder uniquement les .class
            if (f.isFile() && nomFichier.endsWith(".class") && !nomFichier.contains("$")) {
                // Retirer l'extension .class pour obtenir le nom simple de la classe
                String nomClasseSimple = nomFichier.substring(0, nomFichier.length() - 6);
                String nomComplet = nomPackage + "." + nomClasseSimple;

                try {
                    // Charger la classe puis l'analyser avec IntrospecteurClasse
                    Class<?> cls = Class.forName(nomComplet);
                    Classe classeModel = introspecteur.analyserClasse(cls);
                    classesAnalyse.add(classeModel);
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }

        return classesAnalyse;
    }

    /**
     * Retourne les classes du package analysé.
     *
     * @return la liste des classes
     */
    public List<Classe> getClasses() {
        return List.copyOf(classes);
    }

    /**
     * Charge un package, analyse ses classes et détecte leurs relations.
     *
     * @param chemin le dossier des classes compilées
     * @param nomPackage le package à analyser
     */
    public void chargerPackage(String chemin, String nomPackage) {

        PackageImporter importer = new PackageImporter();
        var classesJava = importer.chargerClasses(chemin, nomPackage);

        Map<Class<?>, Classe> classesAnalysees = new LinkedHashMap<>();

        classes.clear();
        relations.clear();

        // Analyse des classes
        for (Class<?> c : classesJava) {
            Classe classe = introspecteur.analyserClasse(c);
            classesAnalysees.put(c, classe);
            classes.add(classe);
        }

        // Détection des relations
        DetecteurRelation detecteur = new DetecteurRelation();

        for (Class<?> c : classesJava) {
            relations.addAll(
                    detecteur.detecterRelations(c, classesAnalysees)
            );
        }
    }

    /**
     * Ajoute une relation au package analysé
     *
     * @param relation : la relation à ajouter dans la liste
     */
    public void ajouterRelation(Relation relation) {
        relations.add(relation);
    }

    /**
     * Retourne les relations du package analysé
     *
     * @return la liste des relations
     */
    
    //le but de cet méthode est de retourner la liste relations
        //=> pour ce faire j'utilise copyOf pour empecher un objet ext de modifier la liste de relation
    public List<Relation> getRelations(){
        return List.copyOf(relations);
    }

}

