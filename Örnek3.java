import java.util.Scanner;

public class Örnek3 {
    //iki kenarı bilinen dik üçgenin hipotenüsü 6.4
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("kenar1 :");
        double kenar1 = input.nextDouble();
        System.out.println("kenar2 :");
        double kenar2 = input.nextDouble();
        double hipotenüs = Math.sqrt(kenar1 * kenar1 + kenar2 * kenar2);
        System.out.println("hipotenüs:"  + hipotenüs);

    }


}

