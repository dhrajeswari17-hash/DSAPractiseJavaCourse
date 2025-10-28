public class Palindrome {
    public static void main(String[] args) {
        int givennumber=512, extractgivennumber,storereversenumber=0;
        while(givennumber>0){
            extractgivennumber=givennumber%10;
            storereversenumber=storereversenumber*10+extractgivennumber;
            givennumber= givennumber/10;

        }
         System.out.println(storereversenumber);

           

        }
       

    }
    

