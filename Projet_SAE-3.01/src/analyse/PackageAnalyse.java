package analyse;

import model.Classe;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class PackageAnalyse {

    private IntrospecteurClasse introspecteur;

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
}

