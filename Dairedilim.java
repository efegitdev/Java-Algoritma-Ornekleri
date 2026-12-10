import java.util.Scanner;
public class Dairedilim {
    public static void main(String[] args) {
        Scanner klavye = new Scanner(System.in);
        System.out.println("Dairenin yarıçapını giriniz: ");
        double r = klavye.nextDouble();
        System.out.println("Daire diliminin açısını giriniz: ");
        double a = klavye.nextDouble(); 
        double alan = (a*Math.PI*Math.pow(r, 2))/360; 
        System.out.println("Daire diliminin alanı: "+ alan);
        
    }

}
