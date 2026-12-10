package model;

import java.util.ArrayList;
import java.util.List;

public class Methode {

    public String visibilite;
    public String nature;
    public String type;
    public String nom;
    public List<Parametre> listeParams = new ArrayList<>();

    public Methode(String visibilite, String nature, String type, String nom){
        this.visibilite = visibilite;
        this.nature = nature;
        this.type = type;
        this.nom = nom;
    }

    public Methode(String visibilite, String nature, String type, String nom, ArrayList<Parametre> listeParam){
        this.visibilite = visibilite;
        this.nature = nature;
        this.type = type;
        this.nom = nom;
        if (listeParam != null && !listeParam.isEmpty()) {
            this.listeParams.addAll(listeParam);
        }
    }
}
