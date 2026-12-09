import java.util.Scanner;
public class ilkikibasamaksonikibasamaktoplamınaesit {
    //1000-9999 sayıları arasındaki ilk ve son 2 basamakların rakamları toplamının eşit olduğu sayıları listeleyen program
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        for (int i = 1; i <10; i++) {
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 10; k++) {
                    for (int m = 0; m < 10; m++) {
                      if(i+j==k+m){
                            System.out.println(1000*i+100*j+10*k+m);
                        }
                          else{}
                        
                    }
                    
                }
                
            }
            
        }
    }

}
