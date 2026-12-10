import java.util.Scanner;

public class Örnek5 {
    // heron üçgen formülü 6.9
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("kenar1:");
        double a = input.nextDouble();
        System.out.println("kenar2:");
        double b = input.nextDouble();
        System.out.println("kenar3:");
        double c = input.nextDouble();
        double u = (a + b + c) / 2;
        double alan = Math.sqrt(u * (u - a) * (u - b) * (u - c));
        System.out.println("alan:" + alan);

    }


}
