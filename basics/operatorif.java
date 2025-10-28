//Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)

import java.util.Scanner;
public class operatorif{
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        Scanner input2 = new Scanner(System.in);
       
        int num1 = input1.nextInt();
        int num2 = input2.nextInt();
        int output;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0); // Reads first character of input
        if(operator == '+')
        {
           output= num1+num2;
            System.out.print(output);


        } if(operator == '-') {
            if (num1>num2){
            output = num1-num2;
                System.out.print(output);
            }
            else{
                output= num2-num1;
                    System.out.print(output);
            }
            if(operator == '*'){
           output= num1*num2;
               System.out.print(output);
            }

        }

       

        }
       


}
