// Girilen sayıyı, kendisinden küçük en yakın ve kendisinden büyük en küçük k katına yuvarlayan program
import java.util.Scanner;
public class örnek647 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Yuvarlamak istediğiniz sayıyı giriniz: ");
        int n = input.nextInt();
         System.out.println("Yuvarlamak istediğiniz katı giriniz: ");
        int k = input.nextInt();
        int sonuç=0;
        int kalan=0;
        int buyuk=0;

        kalan=n%k;
        sonuç=n-kalan;
        buyuk=n+k-kalan;
        
        System.out.println("Kendisine eşit veya küçük en büyük "+k+" katına yuvarlama:  "+sonuç);
        System.out.println("Kendisinden büyük en küçük "+k+" katına yuvarlama:  "+buyuk);

    }
        
}
