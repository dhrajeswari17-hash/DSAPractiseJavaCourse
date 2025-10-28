
import java.util.Scanner;

//Subtract the Product and Sum of Digits of an Integer

public class Sumandsubtract {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int sum =0;
        int prod = 1;
        //num =121
        while (num>0)
        {
           int rem =  num%10;
           prod= prod* rem;
           sum=sum+rem;
           num=num/10;

    
    }
    int res =prod-sum;
    System.out.println(res);
}
          
    
}
    
    

