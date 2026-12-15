public class Livret {
    private int dim,der=-1;
    private Personne[] cont;

    public Livret(int dim){
        this.dim = dim;
        cont = new Personne[dim];
    }

    public boolean ajouter(Personne p){
        if(der < dim-1){
            this.cont[++der] = new Personne(p);
            return true;
        }
        return false;
    }

    public int localiser(Personne p){
        for (int i = 0 ; i < dim ; i++) {
            if(this.cont[i].samepersonne(p)){
                return 1;
            }
        }
        return -1;
    }

    public Livret catallog(int annee){
        Livret cat = new Livret(this.dim);
        Personne p = new Personne("asd", 12, 2, annee);
        for (int i = 0; i < dim; i++) {
            if(this.cont[i].same_year(p)){
                cat.ajouter(this.cont[i]);
            }
        }
        return cat;
    }
    public String toString(){
        String s = "";
        for (int i = 0; i < dim; i++) {
            s+= this.cont[i].toString()+"\n";
        }
        return s;

    }
}
