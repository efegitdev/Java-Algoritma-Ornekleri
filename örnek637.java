//Klavyeden girilen pozitif iki tamsayının bölünmesiyle elde edilen bölüm ve kalanı - bölme ve mod alma operatörleri/komutları kullanmadan - hesaplayan program
import java.util.Scanner;
public class örnek637 {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Bölünecek sayıyı giriniz: ");
    int a=input.nextInt();
     System.out.println("Bölen sayıyı giriniz: ");
    int b=input.nextInt();
   
    int kalan=0;
    int bölüm=0;
    while(a>=b){
        a-=b;
        bölüm++;
    
    }
    kalan=a;
    System.out.println("Bölüm: "+bölüm);
    System.out.println("Kalan: "+kalan);
 }
}
//a=b*sonuc+kalan