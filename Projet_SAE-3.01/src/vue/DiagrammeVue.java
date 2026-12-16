package vue;

import java.util.HashMap;
import java.util.Map;
import analyse.PackageAnalyse;
import javafx.scene.layout.Pane;
import model.Classe;
import model.Relation;

/**
 * Vue permettant de générer et de positionner
 * les éléments du diagramme de classes.
 */
public class DiagrammeVue extends Pane {

    private Map<Classe, ClasseVue> vues = new HashMap<>();

    /**
     * Affiche les classes et les relations du package analysé.
     *
     * @param pkg le package analysé
     */
    public void afficher(PackageAnalyse pkg) {

        getChildren().clear();
        vues.clear();

        int index = 0;

        // Création et positionnement des classes
        for (Classe classe : pkg.getClasses()) {

            ClasseVue vue = new ClasseVue(classe);

            positionnerClasse(vue, index);

            vues.put(classe, vue);

            getChildren().add(vue);

            index++;
        }

        // Création des relations entre les classes
        for (Relation relation : pkg.getRelations()) {

            ClasseVue source = vues.get(relation.getSource());
            ClasseVue cible = vues.get(relation.getCible());

            if (source != null && cible != null) {

                RelationVue lien = new RelationVue(relation, source, cible);

                getChildren().add(0, lien);
            }
        }
    }

    /**
     * Positionne les classes sur une grille de trois colonnes.
     *
     * @param vue la classe graphique à positionner
     * @param index la position de la classe dans la liste
     */
    private void positionnerClasse(ClasseVue vue, int index) {

        int colonne = index % 3;
        int ligne = index / 3;

        int x = 30 + colonne * 260;
        int y = 30 + ligne * 160;

        vue.setLayoutX(x);
        vue.setLayoutY(y);
    }
}