//Print all prime numbers between 1 and N
import java.util.Scanner;

public class cat1q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for (int i = 2; i <= n1; i++) {
            if(i == 2) System.out.println(i);
            if(i % 2 != 0){
            boolean bool = false;
            for(int j = 2; j < i; j++){
                if(i % j == 0){
                    bool = true;
                   break;
                }
            }
            if(!bool) System.out.println(i);
        }
            
        }
    }
}
/*
explanation
first we take the number from the user then we run the loop from 2 to n then if number is 2 then will print if not the ok then we check if the number is odd or even if it is even then we will not take if it's odd the yes the we check if it;s dividable by any number from 2 to that number -1 if yes then it bool = true and it not the prime number and if not the bool = false if will run and we will print that number  */