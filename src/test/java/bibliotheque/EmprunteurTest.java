package bibliotheque;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Tests unitaires pour la classe Emprunteur.
 */
class EmprunteurTest {

    private Emprunteur emprunteur;
    private Livre livre1;
    private Livre livre2;
    private Livre livre3;
    private Livre livre4;

    @BeforeEach
    void setUp() {
        emprunteur = new Emprunteur("Dupont", "Jean", 12345);
        livre1 = new Livre("1984", "George Orwell", 1949);
        livre2 = new Livre("Le Meilleur des mondes", "Aldous Huxley", 1932);
        livre3 = new Livre("Fahrenheit 451", "Ray Bradbury", 1953);
        livre4 = new Livre("La Ferme des animaux", "George Orwell", 1945);
    }

    @Test
    void testConstructeurEtGetters() {
        assertEquals("Jean Dupont", emprunteur.getNomComplet(), "Le nom complet devrait être 'Jean Dupont'");
        assertEquals(12345, emprunteur.getNumeroIdentifiant(), "Le numéro d'identification devrait être 12345");
    }

    @Test
    void testAucunLivreEmprunteAuDepart() {
        assertEquals(0, emprunteur.getNombreLivresEmpruntes(), "L'emprunteur ne devrait avoir aucun livre au départ");
        assertTrue(emprunteur.peutEmprunter(), "L'emprunteur devrait pouvoir emprunter au départ");
    }

    @Test
    void testAjouterUnLivre() {
        boolean resultat = emprunteur.ajouterLivre(livre1);
        assertTrue(resultat, "L'ajout du premier livre devrait réussir");
        assertEquals(1, emprunteur.getNombreLivresEmpruntes(), "L'emprunteur devrait avoir 1 livre");
    }

    @Test
    void testAjouterTroisLivres() {
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);
        emprunteur.ajouterLivre(livre3);

        assertEquals(3, emprunteur.getNombreLivresEmpruntes(), "L'emprunteur devrait avoir 3 livres");
        assertFalse(emprunteur.peutEmprunter(), "L'emprunteur ne devrait plus pouvoir emprunter");
    }

    @Test
    void testLimiteDeTroisLivres() {
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);
        emprunteur.ajouterLivre(livre3);
        boolean resultat = emprunteur.ajouterLivre(livre4);

        assertFalse(resultat, "L'ajout d'un quatrième livre devrait échouer");
        assertEquals(3, emprunteur.getNombreLivresEmpruntes(), "L'emprunteur devrait toujours avoir 3 livres");
    }

    @Test
    void testRetirerLivre() {
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);

        boolean resultat = emprunteur.retirerLivre(livre1);
        assertTrue(resultat, "Le retrait d'un livre emprunté devrait réussir");
        assertEquals(1, emprunteur.getNombreLivresEmpruntes(), "L'emprunteur devrait avoir 1 livre restant");
    }

    @Test
    void testRetirerLivreNonEmprunte() {
        emprunteur.ajouterLivre(livre1);
        boolean resultat = emprunteur.retirerLivre(livre2);

        assertFalse(resultat, "Le retrait d'un livre non emprunté devrait échouer");
        assertEquals(1, emprunteur.getNombreLivresEmpruntes(), "Le nombre de livres ne devrait pas changer");
    }

    @Test
    void testGetLivresEmpruntes() {
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);

        List<Livre> livres = emprunteur.getLivresEmpruntes();
        assertEquals(2, livres.size(), "La liste devrait contenir 2 livres");
        assertTrue(livres.contains(livre1), "La liste devrait contenir livre1");
        assertTrue(livres.contains(livre2), "La liste devrait contenir livre2");
    }

    @Test
    void testEncapsulationListe() {
        emprunteur.ajouterLivre(livre1);
        List<Livre> livres = emprunteur.getLivresEmpruntes();

        // Modifier la liste retournée ne devrait pas affecter l'état interne
        livres.add(livre2);

        assertEquals(1, emprunteur.getNombreLivresEmpruntes(),
                "L'ajout à la liste retournée ne devrait pas modifier l'état interne");
    }

    @Test
    void testRetourEtNouvelEmprunt() {
        // Atteindre la limite
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);
        emprunteur.ajouterLivre(livre3);

        // Retourner un livre
        emprunteur.retirerLivre(livre1);

        // Devrait pouvoir emprunter à nouveau
        assertTrue(emprunteur.peutEmprunter(), "L'emprunteur devrait pouvoir emprunter après un retour");
        assertTrue(emprunteur.ajouterLivre(livre4), "L'emprunt d'un nouveau livre devrait réussir");
    }

    @Test
    void testTroisLivresDifferents() {
        // Emprunter exactement 3 livres
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);
        emprunteur.ajouterLivre(livre3);

        // Vérifier que la liste contient bien les 3 livres
        List<Livre> livres = emprunteur.getLivresEmpruntes();
        assertEquals(3, livres.size(), "La liste devrait contenir exactement 3 livres");
        assertTrue(livres.contains(livre1), "La liste devrait contenir livre1");
        assertTrue(livres.contains(livre2), "La liste devrait contenir livre2");
        assertTrue(livres.contains(livre3), "La liste devrait contenir livre3");
        assertFalse(livres.contains(livre4), "La liste ne devrait pas contenir livre4");
    }

    @Test
    void testRechercherLivreParTitre() {
        emprunteur.ajouterLivre(livre1);
        emprunteur.ajouterLivre(livre2);

        Livre trouve = emprunteur.rechercherLivreParTitre("1984");
        assertNotNull(trouve, "Le livre '1984' devrait être trouvé");
        assertEquals("1984", trouve.getTitre(), "Le titre du livre trouvé devrait être '1984'");

        Livre nonTrouve = emprunteur.rechercherLivreParTitre("Inexistant");
        assertNull(nonTrouve, "Aucun livre ne devrait être trouvé pour un titre inexistant");
    }

    @Test
    void testRechercherLivreIgnoreCase() {
        emprunteur.ajouterLivre(livre2);
        emprunteur.ajouterLivre(livre3);

        Livre trouve = emprunteur.rechercherLivreParTitre("fahrenheit 451");
        assertNotNull(trouve, "La recherche devrait ignorer la casse");
        assertEquals("Fahrenheit 451", trouve.getTitre());
    }
}
