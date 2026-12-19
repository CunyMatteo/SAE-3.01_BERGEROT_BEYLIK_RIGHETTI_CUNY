package analyse;

import model.Association;
import model.Heritage;
import model.Implementation;
import model.Relation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests de la tâche 4.1 : chargement d'un package d'exemple et cas limites.
 * Les packages analysés se trouvent dans test/exemple.
 */
public class PackageAnalyseTest {

    /**
     * Retourne le dossier où sont compilées les classes de test
     * (c'est là que se trouvent aussi les .class des packages d'exemple).
     *
     * @return le chemin du dossier des classes compilées
     */
    private String dossierClasses() throws Exception {
        return new File(PackageAnalyseTest.class.getProtectionDomain()
                .getCodeSource().getLocation().toURI()).getPath();
    }

    /**
     * Compte les relations d'un type donné (Heritage, Implementation ou Association).
     *
     * @param pkg le package analysé
     * @param type le type de relation recherché
     * @return le nombre de relations de ce type
     */
    private int compter(PackageAnalyse pkg, Class<? extends Relation> type) {
        int nb = 0;
        for (Relation r : pkg.getRelations()) {
            if (r.getClass() == type) {
                nb++;
            }
        }
        return nb;
    }

    /**
     * Vérifie si une relation d'un type donné existe entre deux classes.
     *
     * @param pkg le package analysé
     * @param type le type de relation recherché
     * @param source le nom de la classe de départ
     * @param cible le nom de la classe d'arrivée
     * @return true si la relation existe
     */
    private boolean contient(PackageAnalyse pkg, Class<? extends Relation> type,
                             String source, String cible) {
        for (Relation r : pkg.getRelations()) {
            if (r.getClass() == type
                    && r.getSource().getNom().equals(source)
                    && r.getCible().getNom().equals(cible)) {
                return true;
            }
        }
        return false;
    }

    @Test
    public void test_packageComplet_nombreDeClasses() throws Exception {
        PackageAnalyse pkg = new PackageAnalyse();
        pkg.chargerPackage(dossierClasses(), "exemple.complet");

        assertEquals(4, pkg.getClasses().size(), "Forme, Point, Cercle et Disque doivent être chargées");
    }

    @Test
    public void test_packageComplet_troisTypesDeRelations() throws Exception {
        PackageAnalyse pkg = new PackageAnalyse();
        pkg.chargerPackage(dossierClasses(), "exemple.complet");

        assertEquals(3, pkg.getRelations().size(), "il doit y avoir 3 relations");
        assertTrue(contient(pkg, Heritage.class, "Disque", "Cercle"), "Disque hérite de Cercle");
        assertTrue(contient(pkg, Implementation.class, "Cercle", "Forme"), "Cercle implémente Forme");
        assertTrue(contient(pkg, Association.class, "Cercle", "Point"), "Cercle a un attribut Point");
    }

    @Test
    public void test_packageSansRelation() throws Exception {
        PackageAnalyse pkg = new PackageAnalyse();
        pkg.chargerPackage(dossierClasses(), "exemple.sansrelation");

        assertEquals(2, pkg.getClasses().size(), "Chat et Voiture doivent être chargées");
        assertEquals(0, pkg.getRelations().size(), "String et int ne sont pas dans le package : aucune relation");
    }

    @Test
    public void test_liensMultiples_entreDeuxClasses() throws Exception {
        PackageAnalyse pkg = new PackageAnalyse();
        pkg.chargerPackage(dossierClasses(), "exemple.liensmultiples");

        assertEquals(2, compter(pkg, Association.class), "debut et fin donnent deux associations vers Point");
    }

    @Test
    public void test_packageVide(@TempDir File dossierTemporaire) {
        // on crée un dossier de package qui ne contient aucune classe
        new File(dossierTemporaire, "vide").mkdir();

        PackageAnalyse pkg = new PackageAnalyse();
        pkg.chargerPackage(dossierTemporaire.getPath(), "vide");

        assertEquals(0, pkg.getClasses().size(), "aucune classe ne doit être chargée");
        assertEquals(0, pkg.getRelations().size(), "aucune relation ne doit être détectée");
    }

    @Test
    public void test_rechargement_sansDoublons() throws Exception {
        PackageAnalyse pkg = new PackageAnalyse();
        pkg.chargerPackage(dossierClasses(), "exemple.complet");
        pkg.chargerPackage(dossierClasses(), "exemple.complet");

        assertEquals(4, pkg.getClasses().size(), "charger deux fois ne doit pas dupliquer les classes");
        assertEquals(3, pkg.getRelations().size(), "charger deux fois ne doit pas dupliquer les relations");
    }

    @Test
    public void test_cheminInexistant_exception() {
        PackageAnalyse pkg = new PackageAnalyse();

        assertThrows(IllegalArgumentException.class,
                () -> pkg.chargerPackage("dossier/qui/nexiste/pas", "exemple.complet"));
    }

    @Test
    public void test_packageInexistant_exception() throws Exception {
        PackageAnalyse pkg = new PackageAnalyse();
        String dossier = dossierClasses();

        assertThrows(IllegalArgumentException.class,
                () -> pkg.chargerPackage(dossier, "exemple.inconnu"));
    }

    @Test
    public void test_cheminVide_exception() {
        PackageAnalyse pkg = new PackageAnalyse();

        assertThrows(IllegalArgumentException.class,
                () -> pkg.chargerPackage("", "exemple.complet"));
    }
}
