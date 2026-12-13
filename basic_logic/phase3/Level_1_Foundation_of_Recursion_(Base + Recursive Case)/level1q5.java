//Print sum of first n natural numbers recursively
import java.util.Scanner;

public class level1q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        sum_num(1, 0, number);
    }
    public static void sum_num(int n , int sum , int number){
        if(n > number){
            System.out.println(sum);
            return;
        }
        else {
            sum = sum + n;
            sum_num(n+1, sum, number);
        }
    }
}


//main mistake here is i did not stop the function before the base condition
//is not matching and also i add new var that change and goes into the call stack error and never stop so each time in new function it reset beack to one and goes into infinte loop kind of thing
/*
explanation 
form the main method we give a function starting and ending point as well sum as well
then in the function it call the base conditione is till n > number so 1 goes till number we want give as back the sum and return

and recursive case is first we do the sum = sum + n 
and then call the function again with  new sum and and new n+1 so it goes up by one 
 */