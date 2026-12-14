
import java.util.Scanner;

public class etudiant {
    String nom;
    String prenom;
    String adress;


    public void se_presenter(){

    }
    public String getNom(){
        return nom;
    }



    public static void main(String[] args) {
        etudiant mohamed = new etudiant();
        int a;
        String nom;
        System.out.println("mohamed");


        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        nom = sc.next();
        System.out.println("a = " + a);
        System.err.println("nom = " + nom);
    }
}
