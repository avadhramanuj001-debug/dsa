//Print multiplication table of n recursively
import java.util.Scanner;

public class levelq3q7 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number you want table of ");
        int n1 = sc.nextInt();
        Table_of(n1 ,1);
    }
    private static void Table_of(int n , int mutli){
      if(mutli > 10) return;
      System.out.println(" "+ n + " X " + mutli + " = " + n*mutli);
      Table_of(n, mutli+1);
    }
}

/*
explanation 
first in main method we take n = number we want to print the table of 
the in we make the function that take the number and mutli that is for multiple n form 1 to 10 and show the result 

then the base case will be when mutli became the 11 so it will run till 10 not after it 
then we print the that 
and recall the function by not changing the n and changing the mutli by one so it reach to over condition */