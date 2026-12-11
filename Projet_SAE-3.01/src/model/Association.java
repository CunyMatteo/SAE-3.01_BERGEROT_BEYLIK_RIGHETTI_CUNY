package model;

/**
 * Représente une association entre deux classes
 */
public class Association extends Relation{

    public Association(Classe source, Classe cible){
        super(source, cible);
    }
}
