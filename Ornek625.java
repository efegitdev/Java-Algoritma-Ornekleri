//Klavyeden katsayıları girilen ikinci dereceden denklemin köklerini hesaplayan program
import java.util.Scanner;
public class Ornek625 {
   public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("a katsayısını giriniz: ");
       double a=input.nextInt();
       System.out.println("b katsayısını giriniz: ");
       double b=input.nextInt();
       System.out.println("c katsayısını giriniz: ");
       double c=input.nextInt();

       double d = (b*b)-4*a*c;
       double x1,x2;

       if(d>0){
          x1= -b+Math.sqrt(d)/2*a;
          x2= -b-Math.sqrt(d)/2*a;
          System.out.println("Denklemin kökleri: "+x1 +" ve "+ x2);
       } else if(d==0){
          x1= -b/2*a;
          System.out.println("Denklemin kökü: "+x1);
       }else{
        System.out.println("Bu denklemin gerçel kökü yoktur: ");
       }
   }
}
