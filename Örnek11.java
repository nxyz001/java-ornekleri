import java.util.Scanner;

public class Örnek11 {
    // kütle ve molekül ağırlığı bilinen maddenin mol sayısı hesabı 6.12
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("maddenin kütlesini giriniz:");
        double m = input.nextDouble();
        System.out.println("maddenin molekül ağırlığını giriniz:");
        double ma = input.nextDouble();
        double mol = m / ma;
        System.out.println("mol :" + mol);
    }
}