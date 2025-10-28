import java. util.Scanner;
public class Printage {
    public static void main(String args[]){
        //Give an age, print “adult” if age≥18, or print ”Teen”.
        Scanner scanner = new Scanner(System.in);
        //to take the integer
        int age = scanner.nextInt();

        if(age >=18)
        {
       
        System.out.println("adult");
        } 
        else{
            System.out.println("teen");
        }
        scanner.close();
        }



    }

