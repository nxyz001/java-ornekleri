import java.util.Scanner;

public class Örnek20 {
    // Bonus 6.bölüme ait değil
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("yaşınızı giriniz:");
        double yas = input.nextDouble();

        System.out.println("öğrencilik durumunuzu giriniz (evet/hayır) :");
        String ogrenciyim = input.next();

        int ucret = 0;

        if(ogrenciyim.equalsIgnoreCase("evet")){

            if(yas>=30){
                ucret = 15;
            }
            else if(yas<30){
                ucret = 10;
            }
        }

        else if(ogrenciyim.equalsIgnoreCase("hayır")){

            if(yas>=30){
                ucret = 30;
            }
            else if(yas<30){
                ucret = 20;
            }
        }

        else {
            System.out.println("Hatalı giriş! Cevabınız yalnızca 'Evet veya Hayır olmalı.' ");
            return;
        }

        System.out.println("ödeyeceğiniz fiyat:" + ucret + "TL");

    }
}

