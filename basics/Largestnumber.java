
import java.util.Scanner;


//Take 2 numbers as input and print the largest number.
public class Largestnumber {
    public static void main(String[] args) {
        Scanner input1 =new Scanner(System.in);
        int num1 = input1.nextInt();
        Scanner input2 = new Scanner(System.in);
        int num2 = input2.nextInt();
        if (num1>num2){
        System.out.println("Largest number is num1:" + num1);
        }
        else{
            System.out.println("Largest number is num2:" + num2);
        }



    
        

        
    }

    
}
