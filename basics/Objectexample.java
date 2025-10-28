// we have to take age as input with two different objects

class Age{
    int age;
    void assignAge(int num){
        age = num;

    }
    }

public class Objectexample{
    public static void main(String[] args) {
        Age age1 = new Age();
     
        age1.assignAge(10);
        Age age2= age1;
        System.out.println(age1.age);

        
    
    }
}
