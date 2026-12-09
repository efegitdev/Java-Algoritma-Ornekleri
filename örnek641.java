//Girilen pozitif tamsayının iki pozitif tam sayının karelerinin toplamına eşit olup olmadığını kontrol eden program
import java.util.Scanner;
public class örnek641 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Sayı giriniz: ");
        int n=input.nextInt();
        boolean bulundu=false;
        for (int i = 1; i*i <=n; i++) {
            for (int j = 1; j <= i; j++) {
                if(i*i+j*j==n){
                    System.out.println(n+" sayısı "+i+" ve "+j+" sayılarının karelerinin toplamına eşittir");
                    bulundu=true;
                
                }
            }
        }
        if(bulundu==false){
            System.out.println(n+" sayısı iki tam sayının karelerinin toplamına eşit değildir");
        }
    }

}
