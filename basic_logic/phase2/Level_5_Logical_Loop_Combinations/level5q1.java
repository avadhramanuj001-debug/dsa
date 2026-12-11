//Print all numbers whose sum of digits is even (1–100).
import java.util.Scanner;

public class level5q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for(int i = 1; i<=100; i++){
           if(i <= 99){
            int digi = 0;
           digi = i % 10;
           int nm = 0;
           nm = i/10;
           sum = digi + nm;
           if(sum % 2 == 0){
            System.out.println(i);
           }
        }
        else {
            int digi , digi2 = 0;
           digi = i % 100;
           digi2 = i % 10;
           int nm = 0;
           nm = i/100;
           sum = digi + digi2 + nm;
           if(sum % 2 == 0){
            System.out.println(i);
           }
        }

        }
        
    }
}

// read the question more carefully 

/*
explanation 
run the loop form 1 to 100
then one if conditione the  is i < = 99 the if that 
take i % 10 that will give you the last number and i/10 that give so the first number 
sum that up and then check if it equal to even number if yes print that number if not skip
only for the two digit or single digit number not for the 3 digit number that is 100 in this case 
we made extra condition for that is we check i % 100 for the first number  number and i % 10 for the last number and i /100 that will be use 1 and other two 0 which work for this because it 100 
sum and check if even or not 
 */