//Count how many elements are even at an even index.
import java.util.Scanner;

public class cat3q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1[] = {12,2,3,4,5,6,7,8,98,7,6,543,43,21,1,23};
        int Count = 0;
        for (int idx = 0; idx < n1.length; idx++) {
               if(idx % 2 == 0 && n1[idx] % 2 == 0){
                Count++;
               }
        }
          System.out.println("Count: " +Count);
    }
}
/*
explanation
first we take the array and count and see if pos and element both are even then we make the count++ and if not then we move  */