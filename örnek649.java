//dışarıdan girilen  rakamlarının aritmetik ortalamasını hesaplayıp yazdıran program
import java.util.Scanner;
public class örnek649 {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.println("Sayı giriniz(n): ");
      int n = input.nextInt();
      int kalan=0;
      int bölüm=0;
      double toplam=0;
      int basamaksayac=0;
      while(n>0){
       kalan=n%10;
       bölüm=(int)(n/10);
       toplam+=kalan;
       n=bölüm;
        basamaksayac++;
      }
        toplam=toplam/basamaksayac;

        System.out.println("Aritmetik ortalama: "+toplam);
    }

}
