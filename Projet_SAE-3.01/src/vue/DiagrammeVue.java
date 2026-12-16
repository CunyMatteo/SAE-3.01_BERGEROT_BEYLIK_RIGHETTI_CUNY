package vue;

import java.util.HashMap;
import java.util.Map;
import analyse.PackageAnalyse;
import javafx.scene.layout.Pane;
import model.Classe;
import model.Relation;

public class DiagrammeVue extends Pane {

    public void afficher(PackageAnalyse pkg) {

        getChildren().clear();
        vues.clear();

        int index = 0;

        for (Classe classe : pkg.getClasses()) {

            ClasseVue vue = new ClasseVue(classe);

            positionnerClasse(vue, index);

            vues.put(classe, vue);

            getChildren().add(vue);

            index++;
        }
        for (Relation relation : pkg.getRelations()) {

            ClasseVue source = vues.get(relation.getSource());
            ClasseVue cible = vues.get(relation.getCible());

            if (source != null && cible != null) {

                RelationVue lien = new RelationVue(relation, source, cible);

                getChildren().add(0, lien);
            }
        }
    }


    }

    private void positionnerClasse(ClasseVue vue, int index) {

    }
}