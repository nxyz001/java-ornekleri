import java.util.Scanner;

public class Örnek4 {
    // yarıçapı ve açısı bilinen daire diliminin alanı 6.8
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("açı:");
        double x = input.nextDouble();
        System.out.println("yarıçap:");
        double r = input.nextDouble();
        double pi = 3.14;
        double alan = (x*pi*r*r)/360 ;
        System.out.println("alan:" + alan);

    }


}


