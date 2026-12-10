import java.util.Scanner;

public class Örnek6 {
   // potansiyel ve kinetik enerji hesaplama 6.10
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        System.out.println("kütle (kg) : ");
        double m = input.nextDouble();
        System.out.println("hız (m/s) : ");
        double v = input.nextDouble();
        System.out.println("yükseklik (m) : ");
        double h = input.nextDouble();
        double g = 9.81;
        double kinetik = 0.5*m*v*v;
        double potansiyel = m*g*h;
        double toplam = kinetik + potansiyel;

        System.out.println("potansiyel : " + potansiyel);
        System.out.println("kinetik : "  + kinetik);
        System.out.println("toplam : " + toplam);




    }



}
