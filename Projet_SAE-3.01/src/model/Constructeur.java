package model;

import java.util.ArrayList;
import java.util.List;

public class Constructeur {

    private String visibilite;
    private String nom;
    private List<Parametre> listeParametre = new ArrayList<>();

    public Constructeur (String visibilite, String nom){
        this.visibilite = visibilite;
        this.nom = nom;
    }

    public Constructeur (String visibilite, String nom, ArrayList<Parametre> listeParametre){
        this.visibilite = visibilite;
        this.nom = nom;
        if (listeParametre != null && !listeParametre.isEmpty()) {
            this.listeParametre.addAll(listeParametre);
        }
    }

    public void ajouterParametre(Parametre p){
        listeParametre.add(p);
    }
}
