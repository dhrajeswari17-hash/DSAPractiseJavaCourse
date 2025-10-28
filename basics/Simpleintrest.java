//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
import java.util.Scanner;
public class Simpleintrest {
    public static void main(String[] args) {
        Scanner input1= new Scanner(System.in);
        int principal = input1.nextInt();
        Scanner input2= new Scanner(System.in);
        int rate = input2.nextInt();
        Scanner input3= new Scanner(System.in);
        int time = input3.nextInt();
        int simpleintrest;
        simpleintrest= (principal*rate*time)/100;
        System.out.println(simpleintrest);


        

    }
    
}
