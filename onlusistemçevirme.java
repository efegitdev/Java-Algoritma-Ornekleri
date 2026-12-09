import java.util.Scanner;
public class onlusistemçevirme {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     System.out.println("Sayi gir: ");
     int sayi = input.nextInt();
     String sonuc = "";
     int kalan = 0;
     
    while(sayi>0){
      kalan=sayi%2;
      sonuc=kalan+sonuc;
      sayi=sayi/2;
    
       
     }
        System.out.println(sonuc);
    }

}
