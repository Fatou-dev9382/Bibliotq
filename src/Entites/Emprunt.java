package Entites;

public class Emprunt {
    private Date dateEmprunt;
    private Livre livre;
    private Lecteur lector;
    private int delai;
    private int nblivrep;

    public Emprunt(Date dateEmprunt, Livre livre, Lecteur lector, int delai, int nblivrep) {
        this.dateEmprunt = dateEmprunt;
        this.livre = livre;
        this.lector = lector;
        this.delai = delai;
        this.nblivrep = nblivrep;
    }

    public Emprunt() {
    }

    public Date getDateEmprunt() {
        return dateEmprunt;
    }

    public Livre getLivre() {
        return livre;
    }

    public Lecteur getLector() {
        return lector;
    }

    public int getDelai() {
        return delai;
    }

    public int getNblivrep() {
        return nblivrep;
    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "dateEmprunt=" + dateEmprunt +
                ", livre=" + livre +
                ", lector=" + lector +
                ", delai=" + delai +
                ", nblivrep=" + nblivrep +
                '}';
    }
}
