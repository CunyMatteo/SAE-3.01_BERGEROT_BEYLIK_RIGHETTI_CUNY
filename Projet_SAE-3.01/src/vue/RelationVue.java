package vue;

import javafx.geometry.Point2D;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import model.Relation;
import model.Heritage;
import model.Implementation;

/**
 * Représentation graphique d'une relation UML
 */
public class RelationVue extends Group {

    /**
     * Crée un lien graphique entre deux classes
     *
     * @param relation la relation à représenter
     * @param source la boîte de la classe source
     * @param cible la boîte de la classe cible
     */
    public RelationVue(Relation relation, ClasseVue source, ClasseVue cible) {

        Point2D centreSource = getCentre(source);
        Point2D centreCible = getCentre(cible);

        if (centreSource.equals(centreCible)) {
            return;
        }

        Point2D debut = getBord(source, centreCible);
        Point2D fin = getBord(cible, centreSource);

        Line ligne = new Line(debut.getX(), debut.getY(), fin.getX(), fin.getY());

        ligne.setStroke(Color.BLACK);
        ligne.setStrokeWidth(1.5);

        if (relation instanceof Implementation) {
            ligne.getStrokeDashArray().addAll(8.0, 5.0);
        }

        getChildren().add(ligne);

        if (relation instanceof Heritage || relation instanceof Implementation) {ajouterTriangle(ligne, debut, fin);
        }

        setMouseTransparent(true);
    }

    /**
     * Retourne le centre d'une boîte de classe.
     */
    private Point2D getCentre(ClasseVue vue) {
        return new Point2D(
                vue.getLayoutX() + vue.getPrefWidth() / 2,
                vue.getLayoutY() + vue.getPrefHeight() / 2
        );
    }

    /**
     * Calcule le point d'intersection avec le bord de la boîte.
     */
    private Point2D getBord(ClasseVue vue, Point2D cible) {

        Point2D centre = getCentre(vue);
        Point2D direction = cible.subtract(centre);

        double ratioX = vue.getPrefWidth() / 2 / Math.abs(direction.getX());

        double ratioY = vue.getPrefHeight() / 2 / Math.abs(direction.getY());

        return centre.add(direction.multiply(Math.min(ratioX, ratioY))
        );
    }

    /**
     * Ajoute un triangle UML à l'extrémité du lien.
     */
    private void ajouterTriangle(Line ligne, Point2D debut, Point2D fin) {

        Point2D direction = fin.subtract(debut).normalize();
        Point2D base = fin.subtract(direction.multiply(12));

        Point2D perpendiculaire = new Point2D(-direction.getY(), direction.getX()).multiply(7);

        Point2D gauche = base.add(perpendiculaire);
        Point2D droite = base.subtract(perpendiculaire);

        ligne.setEndX(base.getX());
        ligne.setEndY(base.getY());

        Polygon triangle = new Polygon(fin.getX(), fin.getY(), gauche.getX(), gauche.getY(), droite.getX(), droite.getY());

        triangle.setFill(Color.WHITE);
        triangle.setStroke(Color.BLACK);

        getChildren().add(triangle);
    }
}