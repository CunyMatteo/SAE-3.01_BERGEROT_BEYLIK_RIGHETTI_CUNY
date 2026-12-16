package vue;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;


public class FenetrePrincipale {

    private final BorderPane root = new BorderPane();
    private final Button btnImporter = new Button("Importer");
    private final Pane zoneDiagramme = new Pane();
    private final Label lblStatut = new Label("Prêt");

    public FenetrePrincipale() {
        root.setTop(creerBarreActions());
        root.setCenter(creerZoneAffichage());
        root.setBottom(creerBarreStatut());
    }

    private ToolBar creerBarreActions() {
        ToolBar barre = new ToolBar(btnImporter);
        barre.setPadding(new Insets(6, 10, 6, 10));
        return barre;
    }

    private ScrollPane creerZoneAffichage() {
        zoneDiagramme.setPrefSize(1400, 900);
        ScrollPane scrollPane = new ScrollPane(zoneDiagramme);
        scrollPane.setPannable(true);
        return scrollPane;
    }

    private Label creerBarreStatut() {
        lblStatut.setPadding(new Insets(4, 10, 4, 10));
        return lblStatut;
    }

    public BorderPane getRoot() {
        return root;
    }

    public Pane getZoneDiagramme() {
        return zoneDiagramme;
    }

    public Button getBtnImporter() {
        return btnImporter;
    }

    public void setStatut(String texte) {
        lblStatut.setText(texte);
    }
}
