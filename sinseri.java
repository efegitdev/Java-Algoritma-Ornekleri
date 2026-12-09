//Maclaurin serisi ile sin değeri hesaplama
import java.util.Scanner;
public class sinseri {
   public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Açı gir: ");
    double derece = input.nextDouble();
    double x = derece * Math.PI/180;
    int y=1;
    double seri =0;
    int isaret=1;
    for (int i = 1; i <=18; i+=2) {
        double fakto=1;
        for (int j = 1; j <=i; j++) {
         
         fakto = fakto*j;}

         double terim=(Math.pow(x, i)/fakto);
         seri+=terim*isaret;
    
         isaret=isaret*-1;
        
        
    }
      System.out.println(seri);
        
    }

}
// x^n/n! (n tek ol. üz.) ve terim sayisi çift ol. ise negatif ol.tek ise pozitif