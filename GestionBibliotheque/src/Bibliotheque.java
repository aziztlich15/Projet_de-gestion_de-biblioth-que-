import java.lang.reflect.Array;
import java.util.Scanner;

public class Bibliotheque {
    private Ouvrage[] ouvrages = new Ouvrage[10];
    private int nOuvrages;
    Adherent[] adherents = new Adherent[10];
    private int nAdherents;

    public int chercherOuvrage(String titre)
    {
        for(int i=0;i<nOuvrages;i++)
            if(ouvrages[i].getTitre().equals(titre))
                return i;
        return  -1;
    }

    public void ajouterOuvrage(Ouvrage o)
    {
        if(chercherOuvrage(o.getTitre())==-1)//control d unicite//
        {
            ouvrages[nOuvrages] = o;
            nOuvrages++;
        }
        else
            System.out.println("l'ouvrage existe deja!");
    }

    public void modifierOuvrage(String titre, String dateEdition)
    {
        int pos=chercherOuvrage(titre);
        if(pos!=-1)
            ouvrages[pos].setDateEdition(dateEdition);
        else
            System.out.println("l'ouvrage n'existe pas!");
    }

    public void supprimerOuvrage(String titre)
    {
        int pos=chercherOuvrage(titre);
        if(pos!=-1)
        {
            for (int i = pos; i < nOuvrages; i++)
                ouvrages[i] = ouvrages[i + 1];
            nOuvrages--;
        }
        else
            System.out.println("l'ouvrage n'existe pas!");
    }

    public void afficherOuvrages()
    {
        for(int i=0;i<nOuvrages;i++)
            System.out.println(ouvrages[i]);
    }

    public int chercherAdherent(int cin)
    {
        for(int i=0;i<nAdherents;i++)
            if(adherents[i].getCin()==cin)
                return i;
        return  -1;
    }

    public void ajouterAdherent(Adherent a)
    {
        if(chercherAdherent(a.getCin())==-1)
        {
            adherents[nAdherents] = a;
            nAdherents++;
        }
        else
            System.out.println("l'adherent' existe deja!");
    }

    public void modifierAdherent(int cin,String nom)
    {
        int pos=chercherAdherent(cin);
        if(pos!=-1)
            adherents[pos].setNom(nom);
        else
            System.out.println("l'adherent' n'existe pas!");
    }

    public void supprimerAdherent(int cin)
    {
        int pos=chercherAdherent(cin);
        if(pos!=-1)
        {
            for (int i = pos; i < nAdherents; i++)
                adherents[i] = adherents[i + 1];
            nAdherents--;
        }
        else
            System.out.println("l'adherent n'existe pas!");
    }

    public void afficherAdherents()
    {
        for(int i=0;i<nAdherents;i++)
            System.out.println(adherents[i]);
    }

    public void emprunterOuvrage(String titre,int cin)
    {
        int posOuvrage=chercherOuvrage(titre);
        int posAdherent=chercherAdherent(cin);
        if(posOuvrage!=-1 && posAdherent!=-1)
            adherents[posAdherent].setTitre(titre);
    }

    public void rendreOuvrage(int cin)
    {
        int posAdherent=chercherAdherent(cin);
        if(posAdherent!=-1)
            adherents[posAdherent].setTitre("null");
    }

    public float prixTotal()
    {
        float s=0;
        for(int i=0;i<nOuvrages;i++)
            s+=ouvrages[i].calculerPrix();
        return s;
    }
}
