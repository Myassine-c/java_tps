public class Personne {
    private String nom;
    private Date dt;

    public Personne(){
        this.nom = "inconue";
        this.dt = new Date();
    }
    public Personne(String nom, Date dt){
        this.nom = nom;
        this.dt = new Date(dt);
    }

    public Personne(Personne p){
        this.nom = p.nom;
        this.dt = new Date(p.dt);
    }
    public Personne(String nom, int day,int month,int year){
        this.nom =nom;
        this.dt = new Date(day, month, year);
    }

    public boolean samepersonne(Personne p){
        return this.nom.equals(p.nom);
    }

    public int compareage(Personne p){
        return this.dt.compareTo(p.dt);
    }

    public boolean same_year(Personne p){
        return this.dt.same_year(p.dt);
    }

    public String toString(){
        return "nom : "+this.nom + "date : "+this.dt ;
    }

    public static void main(String[] args) {
        Personne p = new Personne("mohamed", 8, 23, 2005);
        Personne f = new Personne("yassine", 12, 12, 2004);
        Personne d = new Personne("yassine", 12, 12, 2004);
        System.out.println(p.compareage(f));
    }
}