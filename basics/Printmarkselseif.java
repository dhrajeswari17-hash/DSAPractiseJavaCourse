
/*Given marks of a student, print on the screen:
    Grade A if marks >= 90
    Grade B if marks 90 >= 70
    Grade C if marks 70 >= 50
    Grade D if marks 50 >= 35
    Fail, otherwise.*/
    
import java.util.Scanner;
public class Printmarkselseif{
     public static void main(String args[])
     {
        Scanner scanner = new Scanner(System.in);
        int marks = scanner.nextInt();
        if (marks>=90){
            System.out.println("Grade A");
        }
            else if (marks >= 70){
                System.out.println("Grade B");
            }
                else if (marks >= 50)
                {
                    System.out.println("Grade C");
                }
                else if(marks>= 35)
                {
                    System.out.println("Grade D");

                }
                else{
                    System.out.println("Fail");
                }
                scanner.close();
        }
     }

