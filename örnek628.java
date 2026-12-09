//klavyeden girilen x değeri için parabol fonksiyonun işaretini hesaplayan program
import java.util.Scanner;
public class örnek628 {
      public static void main(String[] args) {
         Scanner input=new Scanner(System.in);
         System.out.println("X değeri gir: ");
         int x = input.nextInt();
         System.out.println("Fonksiyonun başkatsayısını(a) gir: ");
         int a = input.nextInt();
         System.out.println("Fonksiyonun ikinci başkatsayısını(b) gir: ");
         int b =input.nextInt();
         System.out.println("Fonksiyonun sabitini(c) gir: ");
         int c = input.nextInt();
         int fx  =a*x*x+b*x+c; 
         if( fx > 0 ){
            System.out.println("Fonksiyonun isareti +"+" Sonuç: "+fx);
         }  else if( fx == 0 ){
            System.out.println("Fonksiyon 0 a eşit");
         }        else if( fx < 0 ){
            System.out.println("Fonksiyonun isareti -"+" Sonuç: "+fx);
         }      
      }
}
