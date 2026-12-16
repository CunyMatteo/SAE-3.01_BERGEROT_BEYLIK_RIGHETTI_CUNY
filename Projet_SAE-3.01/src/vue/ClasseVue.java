package vue;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import model.Classe;

/**
 * Représentation graphique d'une classe UML.
 */
public class ClasseVue extends VBox {

    private Classe classe;

    /**
     * Crée une boîte graphique représentant une classe.
     *
     * @param classe la classe à afficher
     */
    public ClasseVue(Classe classe) {

        this.classe = classe;

        Label nom = new Label(classe.getNom());

        setPrefSize(200, 100);
        setAlignment(Pos.CENTER);

        setStyle("-fx-border-color: black;"
                + "-fx-background-color: lightyellow;");

        getChildren().add(nom);
    }

    /**
     * Retourne la classe représentée.
     *
     * @return la classe
     */
    public Classe getClasse() {
        return classe;
    }
}