package model;

import java.util.ArrayList;
import java.util.List;

public class Package {

    public String nom;
    public List<Classe> listeClasse = new ArrayList<>();

    public Package(String nom){
        this.nom = nom;
    }

    public void ajouterClasse(Classe cls) {
        listeClasse.add(cls);
    }
}
