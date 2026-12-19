//Print all numbers between 1 and N that are divisible by both 3 and 5.
import java.util.Scanner;

public class cat1q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        for(int i =1 ; i<=n1; i++){
            if(i % 3 == 0 && i % 5 == 0){
                System.out.println(i);
            }
        }
        
    }
}

/*
explanation
first we take the number  form  ther to 1 to n if any number is divisible 3 and 5 and if yes the print that number  */