public class TP1 {
    public static char h(char c1, char c2)
    {
        return (char)(c1+Math.random()*(c2-c1+1));
    }


    public static  String charString(char...c){
        return new String(c);
    }

    public static double  R(double d1, double d2)
    {
        return (d1+Math.random()*(d2-d1));
    }

    public static String alea_cara(int l, char c1, char c2){
        char[] charelea = new char[l];
        char c3 = (char) (c2 - 1);
        for(int i =0; i < l;i++){
            charelea[i] = h(c1, c2);
        }
        return charString(charelea);
    }

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            System.out.print(h('a','a'));
        }
        System.out.println();
        System.out.println(charString('j','a','v','a'));
        
        for (int i = 0; i < 5; i++) {
            System.out.print(R(1.40, 2.0) + "\t");
        }

        System.out.println();
        System.out.println(alea_cara(3, 'a', 'c'));
    }
}
