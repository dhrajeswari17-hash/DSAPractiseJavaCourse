
import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        //armstrong 145
        Scanner input =new Scanner(System.in);
        int givennumber =input.nextInt();
        //to calculate the length of the number
        int result = 0;
        int compare = givennumber;
        int count = String.valueOf(givennumber).length();
        for (int i = 0; i < count; i++) {
            int base = compare%10;
            result= (int) (result+ Math.pow(base, count));
            compare = compare/10;
        }
        if (result==givennumber){
            System.out.println("This is Armstrong number" +result );
          

        }else
        {
            System.out.println("Not an Armstrong number" );
        }
            




            
        }

    




}
