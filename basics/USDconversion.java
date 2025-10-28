
import java.util.Scanner;


public class USDconversion {
    public static void main(String[] args) {
        //1 usd=87.95 rupees

        Scanner input= new Scanner(System.in);
        System.out.print("Give the indian rupee value that you need to convert");
        int rupee = input.nextInt();
        float dollar = 87.95f;
        float output = rupee*dollar;
        System.out.println("current USD value is " +output);

        
    }
    
}
