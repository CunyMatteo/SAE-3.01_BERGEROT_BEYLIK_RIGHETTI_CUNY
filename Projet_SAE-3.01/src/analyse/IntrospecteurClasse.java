package analyse;

import model.*;

import java.lang.reflect.*;
import java.util.ArrayList;

public class IntrospecteurClasse {

    public Classe analyserClasse(Class<?> cls){
        // Récuperer le nom de la classe
        String nomCls = cls.getSimpleName();

        // Recherche de la nature de la classe (enum, interface, abstraite etc)
        String natureCls;

        if (cls.isInterface()){
            natureCls = "interface";
        }else if (cls.isEnum()){
            natureCls = "enum";
        }else if (Modifier.isAbstract(cls.getModifiers())){
            natureCls = "abstract";
        }else{
            natureCls = "class";
        }

        // Recherche de la visibilite de la classe (public, private, etc)
        int modifsCls = cls.getModifiers();
        String visibiliteCls = rechercheVisibilite(modifsCls);

        // Creer la classe
        Classe classe = new Classe(nomCls, natureCls, visibiliteCls);

        // Recuperer les attributs de la classe
        Field[] tAttribut = cls.getDeclaredFields();

        // Parcourir le tableau des Attributs et ignorer les champs synthetiques
        for (Field f : tAttribut){
            if (f.isSynthetic()){
                continue;
            }

            // Recherche de la visibilite de l'attribut (public, private, etc)
            int modifsAtt = f.getModifiers();
            String visibiliteAtt = rechercheVisibilite(modifsAtt);

            // Recuperer le type de l'attribut
            String typeAtt =  f.getType().getSimpleName();

            // Recuperer le nom de l'attribut
            String nameAtt =  f.getName();
            Attribut att = new Attribut(visibiliteAtt, typeAtt, nameAtt);
            classe.ajouterAttribut(att);
        }

        // Recherche des constructeurs
        Constructor<?>[] tConstructeur = cls.getDeclaredConstructors();

        // Parcourir le tableau des constructeurs et ignore les constructeurs synthetiques
        for (Constructor<?> c : tConstructeur){
            if (c.isSynthetic()){
                continue;
            }

            // Recherche de la visibilite des constructeurs
            int modifsConstruc = c.getModifiers();
            String visibiliteConst = rechercheVisibilite(modifsConstruc);

            // Recherche des parametres de chaque constructeur
            ArrayList<Parametre> listeParamConst = new ArrayList<>();

            // Parcours des parametres et ajout dans une liste
            for (Parameter p : c.getParameters()) {
                String typeParam = p.getType().getSimpleName();
                String nomParam = p.getName();
                Parametre paramModel = new Parametre(typeParam, nomParam);
                listeParamConst.add(paramModel);
            }

            // Creer chaque constructeurs necessaires
            Constructeur construc = new Constructeur(visibiliteConst, nomCls, listeParamConst);
            classe.ajouterConstructeur(construc);
        }

        // Parcourir le tableau des methodes et ignore les methodes synthetiques et methodes de pont
        for (Method m : cls.getDeclaredMethods()){
            if (m.isSynthetic() || m.isBridge()){
                continue;
            }

            // Recherche de la visibilite des methodes
            int modifsMethode = m.getModifiers();
            String visibiliteMethode = rechercheVisibilite(modifsMethode);

            // Recherche de la nature des methodes
            String natureMethode;
            if (Modifier.isAbstract(modifsMethode)) {
                natureMethode = "abstract";
            } else if (Modifier.isStatic(modifsMethode)) {
                natureMethode = "static";
            } else {
                natureMethode = "";
            }

            // Recuperer le type de retour de la methode
            String typeMethode = m.getReturnType().getSimpleName();

            // Recuperer le nom de la methode
            String nomMethode = m.getName();

            // Recherche des parametres de chaque methode
            ArrayList<Parametre> listeParamMethode = new ArrayList<>();

            // Parcours des parametres et ajout dans une liste
            for (Parameter p : m.getParameters()) {
                String typeParam = p.getType().getSimpleName();
                String nomParam = p.getName();
                Parametre paramModel = new Parametre(typeParam, nomParam);
                listeParamMethode.add(paramModel);
            }

            // Creer chaque methode necessaires
            Methode methode = new Methode(visibiliteMethode, natureMethode, typeMethode, nomMethode, listeParamMethode);
            classe.ajouterMethode(methode);
        }
        return classe;
    }

    private String rechercheVisibilite(int modifs) {
        if (Modifier.isPublic(modifs)) {
            return "public";
        } else if (Modifier.isProtected(modifs)) {
            return "protected";
        } else if (Modifier.isPrivate(modifs)) {
            return "private";
        } else {
            return "";
        }
    }
}
