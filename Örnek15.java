import java.util.Scanner;

public class Örnek15 {
    // klavyeden girilen a sayısının b sayısına bölünüp bölünemediği 6.19
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("A tam sayısı giriniz:");
        int A = input.nextInt();
        System.out.println("B tam sayısı giriniz:");
        int B = input.nextInt();

        if (A % B == 0) {
            System.out.println(" A sayısı B sayısına tam bölünebiliyor");

        } else {
            System.out.println("x tek sayıdır");

        }








    }
}