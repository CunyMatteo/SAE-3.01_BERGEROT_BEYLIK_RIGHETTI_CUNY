package analyse;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;

public class PackageImporter {

    public List<Class<?>> chargerClasses(String chemin, String nomPackage) {
        List<Class<?>> listeClasses = new ArrayList<>();

        // verifier que le chemin du dossier est renseigne
        if (chemin == null || chemin.isBlank()) {
            throw new IllegalArgumentException("Le chemin du dossier est vide.");
        }

        // verifier que le dossier existe
        File dossier = new File(chemin);
        if (!dossier.exists() || !dossier.isDirectory()) {
            throw new IllegalArgumentException("Le dossier n'existe pas : " + chemin);
        }

        // verifier que le package est renseigne
        if (nomPackage == null || nomPackage.isBlank()) {
            throw new IllegalArgumentException("Le nom du package est vide.");
        }

        // verifier que le dossier du package existe
        String cheminPkg = nomPackage.replace('.', File.separatorChar);
        File dossierPkg = new File(dossier, cheminPkg);
        if (!dossierPkg.exists() || !dossierPkg.isDirectory()) {
            throw new IllegalArgumentException("Le package est introuvable : " + dossierPkg.getPath());
        }

        // recuperer les noms des fichiers .class
        File[] fichiers = dossierPkg.listFiles();
        if (fichiers == null) {
            return listeClasses;
        }

        List<String> nomsClasses = new ArrayList<>();
        for (File fichier : fichiers) {
            if (fichier.isFile() && fichier.getName().endsWith(".class") && !fichier.getName().contains("$")) {
                String nomFichier = fichier.getName();
                String nomSimple = nomFichier.substring(0, nomFichier.length() - ".class".length());
                String nomComplet = nomPackage + "." + nomSimple;
                nomsClasses.add(nomComplet);
            }
        }

        // charger les classes en memoire
        try {
            URL[] urls = { dossier.toURI().toURL() };
            try (URLClassLoader loader = new URLClassLoader(urls, PackageImporter.class.getClassLoader())) {
                for (String nomComplet : nomsClasses) {
                    Class<?> cls = loader.loadClass(nomComplet);
                    listeClasses.add(cls);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Erreur lors du chargement des classes : " + e.getMessage(), e);
        }

        return listeClasses;
    }
}
