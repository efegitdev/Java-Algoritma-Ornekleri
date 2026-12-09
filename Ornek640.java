//klavyeden girilen b değerine göre a^3-a^2=b ve 0<a<100 olmak üzere denklemi sağlayan a değerlerini yazdıran program
import java.util.Scanner;
public class Ornek640 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Sayı gir: ");
        int b =input.nextInt();
        int sayac = 0;
        for (int a = 1; a < 100; a++) {
            if(Math.pow(a,3 )- Math.pow(a,2 )==b){
             System.out.println(a+" değeri denklemi sağlar. ");
             sayac++;
            }
            
        }
        if(sayac==0){
            System.out.println("0-100 arasında bu denklemi sağlayan bir tamsayı yoktur. ");}

    }

}
