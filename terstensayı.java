import java.util.Scanner;
public class terstensayı {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Sayı giriniz: ");
        int n = input.nextInt();
        
        int kalan=0;
        int bölüm=0;

        while(n>0){
            
        kalan=n%10;

        bölüm=(int)n/10;
        
       System.out.print(kalan);
          n=bölüm;
        }
         
     }
}
