import java.util.Scanner;

public class Örnek12 {
    //  kütlesi ile yarılanma süresi bilinen radyoaktif elementin kaç yarılama geçireceği ve kütlesinin son durumu 6.13
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("maddenin kütlesini giriniz:");
        double Milk = input.nextDouble();
        System.out.println("yarılanma süresini giriniz:");
        double dt = input.nextDouble();
        System.out.println("süreyi giriniz:");
        double t = input.nextDouble();
        double n = t/dt;
        double Mson = Milk / Math.pow(2, n);
        System.out.println(" cismin son kütlesi:" + Mson);
        System.out.println("cisim" + " " + n + " " + "kez yarılama geçirecek");
    }
}