package bibliotheque;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests pour les scénarios d'intégration de la bibliothèque.
 */
class ScenarioBibliothequeTest {

    private ScenarioBibliotheque scenario;

    @BeforeEach
    void setUp() {
        scenario = new ScenarioBibliotheque();
    }

    /**
     * Test du scénario 1: Emprunter deux livres.
     */
    @Test
    void testScenarioEmpruntDeuxLivres() {
        Emprunteur emprunteur = scenario.scenarioEmpruntDeuxLivres();

        assertNotNull(emprunteur, "L'emprunteur ne devrait pas être null");
        assertEquals(2, emprunteur.getNombreLivresEmpruntes(),
            "L'emprunteur devrait avoir emprunté 2 livres");

        // Vérifier que l'emprunteur a bien des livres dans sa liste
        assertNotNull(emprunteur.getLivresEmpruntes(),
            "La liste des livres empruntés ne devrait pas être null");
        assertEquals(2, emprunteur.getLivresEmpruntes().size(),
            "La liste devrait contenir 2 livres");
    }

    /**
     * Test du scénario 2: Emprunter deux livres puis en retourner un.
     */
    @Test
    void testScenarioEmpruntEtRetour() {
        Object[] resultat = scenario.scenarioEmpruntEtRetour();

        assertNotNull(resultat, "Le résultat ne devrait pas être null");
        assertEquals(3, resultat.length, "Le tableau devrait contenir 3 éléments");

        Emprunteur emprunteur = (Emprunteur) resultat[0];
        Livre livre1 = (Livre) resultat[1];
        Livre livre2 = (Livre) resultat[2];

        assertNotNull(emprunteur, "L'emprunteur ne devrait pas être null");
        assertNotNull(livre1, "Le livre 1 ne devrait pas être null");
        assertNotNull(livre2, "Le livre 2 ne devrait pas être null");

        // Vérifier que l'emprunteur n'a plus qu'un seul livre
        assertEquals(1, emprunteur.getNombreLivresEmpruntes(),
            "L'emprunteur devrait avoir 1 livre après avoir retourné le premier");

        // Vérifier que livre1 est disponible (retourné)
        assertTrue(livre1.estDisponible(),
            "Le livre 1 devrait être disponible après avoir été retourné");

        // Vérifier que livre2 n'est pas disponible (toujours emprunté)
        assertFalse(livre2.estDisponible(),
            "Le livre 2 ne devrait pas être disponible car il est toujours emprunté");
    }
}
