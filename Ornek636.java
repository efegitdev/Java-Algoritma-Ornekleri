//Klavyeden girilen bir tamsayının, yine klavyeden girilen pozitif tamsayı üssünü üs alma operatörü kullanmadan hesaplayan program
import java.util.Scanner;
public class Ornek636 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Üssünü almak istediğiniz sayıyı giriniz: ");
        long a = input.nextLong();
        System.out.println("Sayının üssünü giriniz: ");
        long b = input.nextLong();
        long sayac=1;
        long a2 = a;
        if(b==0&&a!=0){
            a=1;
            System.out.println("Sonuc="+a);
        }else if(b==0&&a==0){
            System.out.println("Girdiğiniz değerlere göre sonuç belirsizdir");
        }else if(b<0){
            System.out.println("Girdiğiniz değer geçersizdir.");
        }
        else{
            
        
        while(sayac<b){
          a=a*a2;
          sayac++;
         
        }
        System.out.println(a);
    }
          
         
    }

}
