import java.util.Scanner;
public class ln2seri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Terim sayısı(n) giriniz: ");
        int n=input.nextInt();
        double ln = 1;
        double toplam=0;
        for (int i = 1; i <=2*n; i+=2) {
           ln=1.0/(i*(i+1));
           toplam+=ln;
        }
        System.out.println(toplam);
    }

}
