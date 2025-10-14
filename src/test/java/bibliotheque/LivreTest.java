package bibliotheque;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/**
 * Tests unitaires pour la classe Livre.
 */
class LivreTest {

    private Livre livre;

    @BeforeEach
    void setUp() {
        livre = new Livre("1984", "George Orwell", 1949);
    }

    @Test
    void testConstructeurEtGetters() {
        assertEquals("1984", livre.getTitre(), "Le titre devrait être '1984'");
        assertEquals("George Orwell", livre.getAuteur(), "L'auteur devrait être 'George Orwell'");
        assertEquals(1949, livre.getAnneePub(), "L'année de publication devrait être 1949");
    }

    @Test
    void testLivreDisponibleParDefaut() {
        assertTrue(livre.estDisponible(), "Un livre devrait être disponible par défaut");
    }

    @Test
    void testEmprunterLivreDisponible() {
        boolean resultat = livre.emprunter();
        assertTrue(resultat, "L'emprunt d'un livre disponible devrait réussir");
        assertFalse(livre.estDisponible(), "Le livre ne devrait plus être disponible après l'emprunt");
    }

    @Test
    void testEmprunterLivreDejaEmprunte() {
        livre.emprunter(); // Premier emprunt
        boolean resultat = livre.emprunter(); // Tentative de second emprunt
        assertFalse(resultat, "L'emprunt d'un livre déjà emprunté devrait échouer");
    }

    @Test
    void testRetournerLivre() {
        livre.emprunter();
        livre.retourner();
        assertTrue(livre.estDisponible(), "Le livre devrait être disponible après le retour");
    }

    @Test
    void testToString() {
        String expected = "1984 par George Orwell (1949)";
        assertEquals(expected, livre.toString(), "Le format toString devrait être 'Titre par Auteur (Année)'");
    }

    @Test
    void testEmprunterEtRetournerPlusieursfois() {
        // Premier cycle
        assertTrue(livre.emprunter(), "Premier emprunt devrait réussir");
        livre.retourner();

        // Second cycle
        assertTrue(livre.emprunter(), "Second emprunt après retour devrait réussir");
        assertFalse(livre.estDisponible(), "Le livre ne devrait pas être disponible");
    }

    @Test
    void testAttributsImmutables() throws NoSuchFieldException {
        Field titrefield = Livre.class.getDeclaredField("titre");
        Field auteurField = Livre.class.getDeclaredField("auteur");
        Field anneePubField = Livre.class.getDeclaredField("anneePub");

        assertTrue(Modifier.isFinal(titrefield.getModifiers()),
                "L'attribut 'titre' devrait être immuable");
        assertTrue(Modifier.isFinal(auteurField.getModifiers()),
                "L'attribut 'auteur' devrait être immuable");
        assertTrue(Modifier.isFinal(anneePubField.getModifiers()),
                "L'attribut 'anneePub' devrait être immuable");
    }

    @Test
    void testRetournerLivreDisponible() {
        // Un livre disponible qui n'a jamais été emprunté reste disponible après retour
        assertTrue(livre.estDisponible(), "Le livre devrait être disponible initialement");
        livre.retourner();
        assertTrue(livre.estDisponible(), "Le livre devrait rester disponible après un retour sans emprunt");
    }

    @Test
    void testVisibiliteAttributs() throws NoSuchFieldException {
        Field titreField = Livre.class.getDeclaredField("titre");
        Field auteurField = Livre.class.getDeclaredField("auteur");
        Field anneePubField = Livre.class.getDeclaredField("anneePub");
        Field disponibleField = Livre.class.getDeclaredField("disponible");

        assertTrue(Modifier.isPrivate(titreField.getModifiers()),
                "L'attribut 'titre' devrait être private");
        assertTrue(Modifier.isPrivate(auteurField.getModifiers()),
                "L'attribut 'auteur' devrait être private");
        assertTrue(Modifier.isPrivate(anneePubField.getModifiers()),
                "L'attribut 'anneePub' devrait être private");
        assertTrue(Modifier.isPrivate(disponibleField.getModifiers()),
                "L'attribut 'disponible' devrait être private");
    }

    @Test
    void testVisibiliteMethodesMutantes() throws NoSuchMethodException {
        java.lang.reflect.Method emprunterMethod = Livre.class.getDeclaredMethod("emprunter");
        java.lang.reflect.Method retournerMethod = Livre.class.getDeclaredMethod("retourner");

        int emprunterMod = emprunterMethod.getModifiers();
        int retournerMod = retournerMethod.getModifiers();

        assertFalse(Modifier.isPublic(emprunterMod),
                "La méthode 'emprunter' ne devrait pas être public - seul Emprunteur (dans le même package) doit pouvoir modifier l'état du livre");
        assertFalse(Modifier.isPrivate(emprunterMod),
                "La méthode 'emprunter' ne devrait pas être private - Emprunteur doit pouvoir y accéder");
        assertFalse(Modifier.isProtected(emprunterMod),
                "La méthode 'emprunter' ne devrait pas être protected - visibilité package suffit");

        assertFalse(Modifier.isPublic(retournerMod),
                "La méthode 'retourner' ne devrait pas être public - seul Emprunteur (dans le même package) doit pouvoir modifier l'état du livre");
        assertFalse(Modifier.isPrivate(retournerMod),
                "La méthode 'retourner' ne devrait pas être private - Emprunteur doit pouvoir y accéder");
        assertFalse(Modifier.isProtected(retournerMod),
                "La méthode 'retourner' ne devrait pas être protected - visibilité package suffit");
    }
}
