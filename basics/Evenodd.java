

import java.util.Scanner;
public class Evenodd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = input.nextInt();
        if(num/2==0){
            System.out.println("even number " +num);
        }else
        {
            System.out.println("odd number " +num);
        }


    }
}