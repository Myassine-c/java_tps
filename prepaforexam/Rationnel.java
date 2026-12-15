




public class Rationnel{
    private int num;
    private int den;


    public Rationnel(int num){
        this(num,1);
    }
    public Rationnel(){
        this(0);
    }

    public Rationnel(int num,int den){
        this.num = num;
        this.den = den;
        if(!est_valid()){
            System.err.println("erreur");
            System.exit(0);
        }
    }
    public Rationnel(Rationnel r){
        this.num = r.num;
        this.den = r.den;
    }//Constructeur copie
    private static int pgcd(int a, int b){
        if(0 == b)  return a;
        else    return Math.abs(pgcd(b, a%b));
    } //cette methode est exprime le pcgd

    public boolean est_valid(){
        return this.den!=0;
    }
    public void form_normal(){
        int d = pgcd(this.num, this.den);
        if(d != 1){
            this.num = this.num/d;
            this.den = this.den/d;
        }
    }

    public boolean estUnitaire(){
        return this.num == this.den;
    }
    public boolean estNull() {
        return num == 0;
    }
    public boolean estEntier(){
        return num % den == 0;
    }

    public String toString(){
        if(estUnitaire()) return 1 + "";
        if(estNull())   return 0 + "";
        if(estEntier()) return num / den + "";
        if(den < 0){
            den = -den;
            num = -num;
            return this.num+"/"+this.den;
        }
        return num+"/"+den;
    }
    public Rationnel additionner(Rationnel r){
        int numerateur = (this.num * r.den) + (this.den * r.num);
        int denomerateur = (this.den * r.den);
        return new Rationnel(numerateur,denomerateur);
    }
    public Rationnel opposer(){
        return new Rationnel(-this.num,this.den);
    }
    public Rationnel soustraction(Rationnel r){
        return this.additionner(r.opposer());
    }
    public Rationnel multiplication(Rationnel r){
        return new Rationnel(this.num * r.num, this.den * r.den);
    }
    public Rationnel inverse(){
        return new Rationnel(den,num);
    }
    public Rationnel division(Rationnel r){
        return this.multiplication(r.inverse());
    }

    public static void main(String[] args) {
        Rationnel a = new Rationnel(-8,-1);
        Rationnel d = new Rationnel(a);
        Rationnel c = a.additionner(d);

        
        System.out.println(c);
        //System.out.println(pgcd(4, 2));
        System.out.println(d.est_valid());
        // a.form_normal();
        System.out.println(d);
    }

}
