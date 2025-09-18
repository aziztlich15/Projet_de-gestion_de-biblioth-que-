import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Livre l = new Livre("POO/C++","01-01-2018","Ahmed BENMANSOUR");
        Document d = new Document("Projet C++","20-12-2024",2);
        Adherent a = new Adherent(1,"cherni","aziz",20,1);
        Bibliotheque b = new Bibliotheque();
        b.ajouterAdherent(a);
        int choix1,choix2;
        do {
            System.out.println("1. Ajouter un Ouvrage");
            System.out.println("2. Modifier un Ouvrage");
            System.out.println("3. Supprimer un Ouvrage");
            System.out.println("4. Afficher les Ouvrages");
            System.out.println("5. Afficher le Prix Total");
            System.out.println("6. Emprunter un Ouvrage");
            System.out.println("7. Rendre un Ouvrage");
            System.out.println("8. Afficher les Adherents");
            System.out.println("0. Quitter");
            System.out.println("Choisir une fonctionnalite: ");
            Scanner sc1 = new Scanner(System.in);
            choix1 = sc1.nextInt();
            switch (choix1)
            {
                case 1:
                    System.out.println("1.1 Ajouter un Livre");
                    System.out.println("1.2 Ajouter un Document");
                    Scanner sc2 = new Scanner(System.in);
                    choix2 = sc2.nextInt();
                    switch (choix2)
                    {
                        case 1:
                            b.ajouterOuvrage(l);break;
                        case 2:
                            b.ajouterOuvrage(d);break;
                    }break;
                case 2:
                    b.modifierOuvrage("Projet C++","18-12-2024");break;
                case 3:
                    b.supprimerOuvrage("Projet C++");break;
                case 4:
                    b.afficherOuvrages();break;
                case 5:
                    System.out.println("Prix Total: " + b.prixTotal());break;
                case 6:
                    b.emprunterOuvrage("Projet C++",1);break;
                case 7:
                    b.rendreOuvrage(1);break;
                case 8:
                    b.afficherAdherents();break;
            }
        }while(choix1!=0);
        }
}