package model;

import java.util.ArrayList;
import java.util.List;

public class Classe {

    public String nom;
    public String nature;
    public String visibilite;
    public List<Attribut> listeAttribut = new ArrayList<>();
    public List<Methode> listeMethode = new ArrayList<>();

    public Classe(String visibilite, String nature, String nom){
        this.visibilite = visibilite;
        this.nature = nature;
        this.nom = nom;
    }

    public void ajouterAttirbut(Attribut atb){
        listeAttribut.add(atb);
    }

    public void ajouterMethode(Methode mtd){
        listeMethode.add(mtd);
    }


}
