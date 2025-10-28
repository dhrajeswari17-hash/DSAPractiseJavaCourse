
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int count =input.nextInt();
       
        int firstnum=0;
        int secondnum = 1;
        int thirdnum;
        int i;
        for(i=0; i<count; i++){
            System.out.print(firstnum +" ");
            thirdnum = firstnum+secondnum;
            firstnum = secondnum;
            secondnum=thirdnum;

        }

        
    }
    
}
