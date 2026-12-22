//Given marks of students, find how many passed (>= 40).
import java.util.Scanner;

public class cat5q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {46,1,45,6,7,78,6,54,300};
        int count = 0;
        for (int idx = 0; idx < arr.length; idx++) {
            if(arr[idx] >= 40){
                count++;
            }
        }
         System.out.println("this many students pass " +count);
    }
}
/*
explanation
first  we take the marks then make count and run the loop if mark >= 40 they pass and we make the count++ and after the loop we print  */