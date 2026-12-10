import java.util.Scanner;
public class Örnek14 {
    // 2. dereceden polinom oluşturma örnek 6.24
    public static void main(String[] args){
        double x1,x2,ktop, kcarp;
        Scanner klavye=new Scanner (System.in);
        System.out.print("1. kök: ");
        x1=klavye.nextDouble();
        System.out.print("2. kök: ");
        x2=klavye.nextDouble();
        ktop=x1+x2;
        kcarp=x1*x2;
        if (ktop<0) System.out.print("\nx^2+"+(-1)*ktop+"x");
        else System.out.print("\nx^2-"+ktop+"x");
        if (kcarp<0) System.out.print (kcarp);
        else System.out.print ("+"+kcarp);


    }

}