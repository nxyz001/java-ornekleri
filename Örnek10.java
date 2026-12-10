import java.util.Scanner;

public class Örnek10 {
    // yarıçapı bilinen kürenin alanı ve hacmi 6.7
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("yarıçap:");
        double r = input.nextDouble();
        double pi = 3.14;
        double alan = 4 * pi * r * r;
        double hacim = (4 * pi * r * r * r) / 3;
        System.out.println("alan:" + alan);
        System.out.println("hacim:" + hacim);
    }
}