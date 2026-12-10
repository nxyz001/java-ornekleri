import java.util.Scanner;

public class Örnek8 {

    // dereceyi radyan ve grada dönüştürme 6.2

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("derece cinsinden bir açı giriniz:");
        int x = input.nextInt();
        double pi = 3.14;
        double y = x*pi/180;
        double z = x*200/180;
        System.out.println(" x derece "  +  "=" + y + "radyan");
        System.out.println(" x derece "  +  "=" + z + "grad");








    }

}
