import java.util.Scanner;

public class Örnek2 {
    // sinüs ile üçgenin alanı formülü 6.3
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("kenar1 :");
        double kenar1 = input.nextDouble();
        System.out.println("kenar2:");
        double kenar2 = input.nextDouble();
        System.out.println("iki kenar arasındaki açı (x) :");
        double x = input.nextDouble();
        double pi = 3.14;
        double alan = kenar1*kenar2*Math.sin(Math.toRadians(x))/2;

        System.out.println("alan:" + alan);



    }


}