import java.util.Objects;

public abstract class Ouvrage {
    protected String titre;
    protected String dateEdition;

    public Ouvrage(String titre, String dateEdition) {
        this.titre = titre;
        this.dateEdition = dateEdition;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDateEdition() {
        return dateEdition;
    }

    public void setDateEdition(String dateEdition) {
        this.dateEdition = dateEdition;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ouvrage ouvrage = (Ouvrage) o;
        return Objects.equals(titre, ouvrage.titre);
    }

    public abstract float calculerPrix();//une methode abstraite//
}
