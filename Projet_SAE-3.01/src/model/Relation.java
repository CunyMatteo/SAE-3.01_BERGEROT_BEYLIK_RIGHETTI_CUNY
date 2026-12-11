package model;

/**
 * Représente une relation entre deux classes du diagramme
 */
public abstract class Relation {
    private final Classe source;
    private final Classe cible;

    public Relation(Classe source, Classe cible) {
        this.source = source;
        this.cible = cible;
    }

    //getter :

    public Classe getSource(){
        return source;
    }

    public Classe getCible(){
        return cible;
    }


}
