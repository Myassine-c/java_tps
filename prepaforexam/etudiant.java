
import java.util.*;


public class etudiant {
    String nom;
    String prenom;
    String adress;


    public etudiant(String nom, String prenom, String adress)
    {
        this.nom = nom;
        this.prenom=prenom;
        this.adress=adress;
    }

    public void se_presenter(){}

    public String getNom(){
        return nom;
    }



    public static void main(String[] args) {
        etudiant mohamed = new etudiant("mohamed", "elkhatibi", "lot el koora");
        
        System.out.printf("%s %s",mohamed.nom,mohamed.prenom);
        // int a;
        // String nom;

        //int b = 99;
        System.out.println();
        System.out.println((char) b);

        // Scanner sc = new Scanner(System.in);
        // a = sc.nextInt();
        // nom = sc.next();
        // System.out.println("a = " + a);
        // System.err.println("nom = " + nom);
        // sc.close();
    }
}
