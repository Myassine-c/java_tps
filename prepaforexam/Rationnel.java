import java.util.*;
import java.io.*;

public class Rationnel{
    private int num;
    private int den;


    public Rationnel(int num,int den){
        this.num = num;
        this.den = den;
    }
    private static int func(int a, int b){
        if(0 == b)  return a;
        else    return Math.abs(func(b, a%b));
    } //cette methode est exprime le pcgd

    

    public static void main(String[] args) {
        Rationnel a = new Rationnel(8,0);
        System.out.println(func(4, 2));
    }

}
