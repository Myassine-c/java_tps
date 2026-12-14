public class TD1 {
    static boolean estpetit(int a, int b){
        return a-b<0;
    }

    static void echanger(int[] T, int i, int j){
        int temp = T[i];
        T[i] = T[j];
        T[j] = temp;
    }
    
    static void afficher(int[] T){
        for(int i: T){
            System.out.println(i);
        }
    }

    static void copie(int[] T, int[] A, int debut, int fin){
        for(int i = debut; i < fin ; i++){
            T[i] = A[i];
        }
    }

    static boolean  estTrie(int[] T, int debut, int fin){
        for(int i = debut+1; i <fin; i++){
            if(estpetit(T[i], T[i-1]))
                return false;
        }
        return true;
    }

    static void fusion(int[] T,int[] aux, int deb, int mill, int fin){
        int i = deb, j = mill;
        for (int k = deb; k < fin; k++){

            if(i==mill){
                aux[k] = T[j];
                j++;
            }
            else if(j == fin){
                aux[k] = T[i];
                i++;
            }
            else if(estpetit(T[i], T[j]))
            {
                aux[k] = T[i];
                i++;
            }
            else{
                aux[k] = T[j];
                j++;
            }
        }
        copie(T, aux, deb, fin);
    }

    static void fusiontri(int[] t, int[] aux, int debut, int fin) {
        if (fin-debut<=1){
            return;
        }
        int mil = debut+(fin - debut)/2;
        fusiontri(t, aux, debut, mil);
        fusiontri(t, aux, mil, fin);


        fusion(t, aux, debut, mil, fin);
    }
    public static void main(String[] args) {
        int[] tab = new int[10];
        int[] tab1 = {5,2,3,4,5};
        int[] tab2 = {4,5,6,7,8,0,1,2,3,4};
        int[] aux = new int[10];

        System.out.println("tri de tab1");
        fusiontri(tab1, aux, 0, tab1.length);
        afficher(tab1);

        // System.out.println("avant la fision de tab2");
        // afficher(tab2);

        // fusion(tab2, aux, 0, 5, 10);
        // System.out.println("apres fusion");
        // afficher(tab2);

        // System.out.println("Trier : " + estTrie(tab1, 0, tab1.length));

        // System.out.println(TD1.estpetit(5, 7));
        // for(int val:tab1){
        //     System.out.println(val);
        // }
        // System.out.println("/////////////\\\\\\\\");
        // TD1.echanger(tab1, 1, 2);
        // for(int val:tab1){
        //     System.out.println(val);
        // }
        // System.out.println("/////////////////");
        // afficher(tab2);

        // System.out.println("copie de tab: ");
        // TD1.copie(tab, tab1, 0, tab1.length);
        // for(int val: tab){
        //     System.out.println(val);
        // }
    }
}
