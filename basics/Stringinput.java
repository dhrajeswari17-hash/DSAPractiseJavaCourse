//Take name as input and print a greeting message for that particular name.

import java.util.Scanner;
public class Stringinput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name");
        String a = input.nextLine();
        System.out.print("Hi " +a + ", how are you ");
        
    }
    
}
