import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
      Scanner input= new Scanner(System.in);
      System.out.println("Sayı giriniz: ");
      int n = input.nextInt(); 
      int x = 1;
      int y=0;
      int toplam=0;
      for (int i = 1; i <= n; i++) {
         toplam=x+y;
         y = x;
         x = toplam;
         System.out.print(y+",");
          
      }
    }

}
