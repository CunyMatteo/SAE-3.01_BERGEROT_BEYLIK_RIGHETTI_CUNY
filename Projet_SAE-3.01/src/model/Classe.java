package model;

import java.util.ArrayList;
import java.util.List;

public class Classe {

    private String nom;
    private String nature;
    private String visibilite;
    private List<Attribut> listeAttribut = new ArrayList<>();
    private List<Methode> listeMethode = new ArrayList<>();
    private List<Constructeur> listeConstructeur = new ArrayList<>();

    public Classe(String visibilite, String nature, String nom){
        this.visibilite = visibilite;
        this.nature = nature;
        this.nom = nom;
    }

    public String getNom(){
        return nom;
    }

    public void ajouterAttribut(Attribut atb){
        listeAttribut.add(atb);
    }

    public void ajouterMethode(Methode mtd){
        listeMethode.add(mtd);
    }

    public void ajouterConstructeur(Constructeur c){
        listeConstructeur.add(c);
    }

}
