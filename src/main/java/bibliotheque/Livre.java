package bibliotheque;

/**
 * Représente un livre dans la bibliothèque.
 */
public class Livre {
    private String titre;
    private String auteur;
    /** Année de publication */
    private int anneePub;
    private boolean disponible;

    /**
     * Constructeur pour créer un livre.
     *
     * @param titre le titre du livre
     * @param auteur l'auteur du livre
     * @param anneePub l'année de publication du livre
     */
    public Livre(String titre, String auteur, int anneePub) {
        // TODO: Initialiser les attributs
        // Le livre doit être disponible par défaut
    }

    /**
     * Retourne le titre du livre.
     *
     * @return le titre
     */
    public String getTitre() {
        // TODO: Retourner le titre
        return null;
    }

    /**
     * Retourne l'auteur du livre.
     *
     * @return l'auteur
     */
    public String getAuteur() {
        // TODO: Retourner l'auteur
        return null;
    }

    /**
     * Retourne l'année de publication du livre.
     *
     * @return l'année de publication
     */
    public int getAnneePub() {
        // TODO: Retourner l'année de publication
        return 0;
    }

    /**
     * Vérifie si le livre est disponible pour l'emprunt.
     *
     * @return true si disponible, false sinon
     */
    public boolean estDisponible() {
        // TODO: Retourner l'état de disponibilité
        return false;
    }

    /**
     * Emprunte le livre s'il est disponible.
     *
     * @return true si l'emprunt a réussi, false si le livre n'est pas disponible
     */
    public boolean emprunter() {
        // TODO: Vérifier si le livre est disponible
        // Si oui, marquer comme non disponible et retourner true
        // Sinon, retourner false
        return false;
    }

    /**
     * Retourne le livre à la bibliothèque.
     */
    public void retourner() {
        // TODO: Marquer le livre comme disponible
    }

    /**
     * Retourne une représentation textuelle du livre.
     * Format: "Titre par Auteur (Année)"
     *
     * @return la représentation textuelle
     */
    @Override
    public String toString() {
        // TODO: Retourner la représentation au format demandé
        return null;
    }
}
