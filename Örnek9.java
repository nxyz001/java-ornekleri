import java.util.Scanner;

public class Örnek9 {
    // cosinüs ile üçgenin üçüncü kenarını veren formülü 6.5
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("kenar1 :");
        double kenar1 = input.nextDouble();
        System.out.println("kenar2:");
        double kenar2 = input.nextDouble();
        System.out.println("iki kenar arasındaki açı (x) :");
        double x = input.nextDouble();
        double kenar3 = Math.sqrt(kenar1 * kenar1 + kenar2 * kenar2 - 2 * kenar1 * kenar2 * Math.cos(Math.toRadians(x)));

        System.out.println("3. kenar:" + kenar3);


    }
}