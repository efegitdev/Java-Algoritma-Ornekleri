//10000 e kadar armstrong sayılarını yazdıran program
public class Armstrongsayısı {
       public static void main(String[] args) {
          
          
          
        for (int a = 1; a < 10000; a++){
             int basamak=0;
             int kalan=0;
             int sonuc = 0;
             int n = a;
             int sayi=a;
           while(n>0){
        
            n=n/10;
            basamak++;
           }
             while(sayi>0){
            kalan=sayi%10;
            sayi=sayi/10;
            sonuc+=(int)Math.pow(kalan, basamak);

           }
            if(sonuc==a){
                System.out.println(sonuc+" bir armstrong sayısıdır");
            }
        }
           
       }
  }
