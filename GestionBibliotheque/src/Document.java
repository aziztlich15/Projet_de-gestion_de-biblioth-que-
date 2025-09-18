import java.util.Objects;

public class Document extends Ouvrage{
    private int nExemplaires;

    public Document(String titre, String dateEdition, int nExemplaires) {
        super(titre, dateEdition);
        this.nExemplaires=nExemplaires;
    }

    public int getnExemplaires() {
        return nExemplaires;
    }

    public void setnExemplaires(int nExemplaires) {
        this.nExemplaires = nExemplaires;
    }

    @Override
    public String toString() {
        return "Document{" +
                "titre='" + titre + '\'' +
                ", dateEdition='" + dateEdition + '\'' +
                ", nExemplaires=" + nExemplaires +
                '}';
    }

    @Override
    public float calculerPrix() {
        return 10*nExemplaires;
    }
}
