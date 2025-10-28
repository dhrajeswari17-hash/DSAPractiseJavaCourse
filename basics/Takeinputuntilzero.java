
import java.util.Scanner;

public class Takeinputuntilzero {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int num;
    int max =1;
    
        while (true) {
            num = input.nextInt();
           



            if (num == 0) {
                break;
            }
            if (num > max) {
                max = num;
            }



        
    
    }
     System.out.println(num);
    
    }
}
