
import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int num = input.nextInt();//4


        for (int i=1; num>=i; i++ ){
            if(num%i ==0){
            System.out.println(i);
            }

        }

    }
    
}
