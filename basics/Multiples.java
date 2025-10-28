//All the multiples of 2 till 50 in a for loop
import java.util.Scanner;

public class Multiples{
    public static void main(String args[]){
        Scanner scanner = new Scanner (System.in);
        int i = scanner.nextInt();
        if (i>0){
        for(; i<=50; i = i+2)
        {
            System.out.println(i);
        }
    }

    }

}