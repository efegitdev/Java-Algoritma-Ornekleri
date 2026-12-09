//Klavyeden girilen bir noktanın ax+by+c doğrusunun üzerinde olup olmadığını,eğer değilse uzaklığını hesaplayan program
import java.util.Scanner;
public class örnek629 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("a değeri giriniz: ");
        int a = input.nextInt();
        System.out.println("b değeri giriniz: ");
        int b = input.nextInt();
        System.out.println("c değeri giriniz: ");
        int c = input.nextInt();

        System.out.println("x1 noktasını giriniz: ");
        int x1 = input.nextInt();

        System.out.println("y1 noktasını giriniz: ");
        int y1 = input.nextInt();
        if(a*x1+b*y1+c==0){
            System.out.println("Girilen"+(x1+","+y1)+"noktası doğru üzerindedir.");
        }else{
            double uzaklık = 0;
            uzaklık=Math.abs((a*x1+b*y1+c))/Math.sqrt((a*a)+(b*b));
             System.out.println("Girilen "+(x1+","+y1)+" noktasının doğruya uzaklığı "+uzaklık+" birimdir.");
        }
        
    }

}
