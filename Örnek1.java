import java.util.Scanner;

public class Örnek1 {
    // üçgenin alanı örnek 6.1
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("kenar uzunluğugu:");
        double kenar = input.nextDouble();
        System.out.println("yükseklik:");
        double h = input.nextDouble();
        double alan = (kenar*h) / 2 ;
        System.out.println("alan:"+ alan);


    }


}


