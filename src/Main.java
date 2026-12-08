import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Введите N = ");
        int n = in.nextInt();

        double d = 0.0;
        double s = 0.0;

        for(double i = 1; i <= n; i++){
            d = d + Math.sin(i);
            s = s + 1.0 / d;
        }

        System.out.println("Сумма = " + s);
    }

}