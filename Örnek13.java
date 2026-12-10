import java.util.Scanner;

public class Örnek13 {
    // girilen sayının tek mi çift mi olduğu 6.18
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("x tam sayısı giriniz:");


        int x = input.nextInt();

        if (x % 2 == 0) {
            System.out.println("x çift sayıdır");

        } else {
            System.out.println("x tek sayıdır");

        }








    }
}