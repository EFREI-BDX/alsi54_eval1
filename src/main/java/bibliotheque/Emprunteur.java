package bibliotheque;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un emprunteur (étudiant ou personnel) de la bibliothèque.
 */
public class Emprunteur {
    private final String nom;
    private final String prenom;
    private final int numeroIdentifiant;
    private final List<Livre> livresEmpruntes;
    private static final int MAX_EMPRUNTS = 3;

    /**
     * Constructeur pour créer un emprunteur.
     *
     * @param nom le nom de l'emprunteur
     * @param prenom le prénom de l'emprunteur
     * @param numeroIdentifiant le numéro d'identification unique
     */
    public Emprunteur(String nom, String prenom, int numeroIdentifiant) {
        // TODO: Initialiser les attributs
        // N'oubliez pas d'initialiser la liste des livres empruntés
        this.nom = null;
        this.prenom = null;
        this.numeroIdentifiant = 0;
        this.livresEmpruntes = null;
    }

    /**
     * Retourne le nom complet de l'emprunteur.
     * Format: "Prénom Nom"
     *
     * @return le nom complet
     */
    public String getNomComplet() {
        // TODO: Retourner le nom complet au format demandé
        return null;
    }

    /**
     * Retourne le numéro d'identification.
     *
     * @return le numéro d'identification
     */
    public int getNumeroIdentifiant() {
        // TODO: Retourner le numéro d'identification
        return 0;
    }

    /**
     * Retourne le nombre de livres actuellement empruntés.
     *
     * @return le nombre de livres empruntés
     */
    public int getNombreLivresEmpruntes() {
        // TODO: Retourner le nombre de livres dans la liste
        return 0;
    }

    /**
     * Vérifie si l'emprunteur peut emprunter un nouveau livre.
     * Un emprunteur peut emprunter au maximum 3 livres.
     *
     * @return true si l'emprunteur peut emprunter, false sinon
     */
    public boolean peutEmprunter() {
        // TODO: Vérifier si le nombre de livres empruntés est inférieur à MAX_EMPRUNTS
        return false;
    }

    /**
     * Ajoute un livre à la liste des livres empruntés.
     *
     * @param livre le livre à ajouter
     * @return true si l'ajout a réussi, false si l'emprunteur a atteint la limite
     */
    public boolean ajouterLivre(Livre livre) {
        // TODO: Vérifier si l'emprunteur peut emprunter
        // Si oui, ajouter le livre à la liste et retourner true
        // Sinon, retourner false
        return false;
    }

    /**
     * Retire un livre de la liste des livres empruntés.
     *
     * @param livre le livre à retirer
     * @return true si le livre a été retiré, false si le livre n'était pas dans la liste
     */
    public boolean retirerLivre(Livre livre) {
        // TODO: Retirer le livre de la liste
        // Retourner true si le livre était présent, false sinon
        return false;
    }

    /**
     * Retourne une copie de la liste des livres empruntés.
     *
     * @return une nouvelle liste contenant les livres empruntés
     */
    public List<Livre> getLivresEmpruntes() {
        // TODO: Retourner une nouvelle ArrayList contenant les livres empruntés
        // (ne pas retourner directement livresEmpruntes pour respecter l'encapsulation)
        return null;
    }

    /**
     * Recherche un livre emprunté par son titre.
     *
     * @param titre le titre du livre à rechercher
     * @return le livre trouvé, ou null si aucun livre avec ce titre n'est emprunté
     */
    public Livre rechercherLivreParTitre(String titre) {
        // TODO: Parcourir la liste des livres empruntés
        // Retourner le livre dont le titre correspond (ignorez la casse)
        // Retourner null si aucun livre ne correspond
        return null;
    }
}
