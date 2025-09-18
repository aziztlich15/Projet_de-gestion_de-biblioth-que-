import java.util.Objects;

public class Livre extends Ouvrage{
    private String auteur;

    public Livre(String titre, String dateEdition, String auteur) {
        super(titre, dateEdition);
        this.auteur = auteur;
    }

    public String getAuteur() {
        return auteur;
    }


    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    @Override
    public String toString() {
        return "Livre{" +
                "titre='" + titre + '\'' +
                ", dateEdition='" + dateEdition + '\'' +
                ", auteur='" + auteur + '\'' +
                '}';
    }

    @Override
    public float calculerPrix() {
        return 10;
    }
}
