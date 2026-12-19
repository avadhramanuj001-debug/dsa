//Print the middle character(s) of a string
import java.util.Scanner;

public class cat3q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        int n = n1.length()/2;

        if(n1.length() % 2 == 0){
            char middle1 = n1.charAt(n-1);
            char middle2 = n1.charAt(n);
              
            System.out.println("this is the middle characters of string " + n1);
            System.out.println( middle1 + "" + middle2); 
        }
        if(n1.length() % 2 != 0){
            char middle = n1.charAt(n);
            System.out.println("this is the middle character of string " + n1);
            System.out.println(middle);
        }
        
    }
}
/*
explanation
first we take the string and then there middle and then we check the length is even or not if even then print the middle as well middle - 1 and if not then if length is odd is only print the middle part  */