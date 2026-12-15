import java.io.*;
import java.util.*;

public class tp1 {

    public static void main(String[] args) throws Exception
    {
        File f1 = new File("meteo.txt");
        Scanner op = new Scanner(f1);
        op.useLocale(Locale.FRANCE);

        double d1 = op.nextDouble();
        while (op.hasNextDouble()) {
            double d2 = op.nextDouble();
            System.out.println("de "+d1+" a "+d2+", variation = "+(d2-d1));
            d1 = d2;
        }
        op.close();
    }
}