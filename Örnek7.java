import java.util.Scanner;

public class Örnek7 {
   // direnç ve akımı bilinen kablonun gerilimi 6.14
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Direnç:");
        double R = input.nextDouble();
        System.out.println("Akım:");
        double I = input.nextDouble();
        double gerilim = R * I;
        System.out.println("gerilim :" + gerilim);


    }
}