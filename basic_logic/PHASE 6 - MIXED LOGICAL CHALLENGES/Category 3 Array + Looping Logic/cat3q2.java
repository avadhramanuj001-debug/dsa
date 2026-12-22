//Count how many positive, negative, and zero elements are in an array.
import java.util.Scanner;

public class cat3q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,45,6,0,-89};
        int pos = 0;
        int neg = 0;
        int zero = 0;
        
        for (int idx = 0; idx < arr.length; idx++) {
            if(arr[idx] > 0)    pos++;
            else if(arr[idx] < 0)  neg++;
            else if(arr[idx] == 0)  zero++; 
        }

        System.out.println("pos " + pos + "  neg  " + neg + " zero " + zero);
    
    
    }
}
/*
explanation
first we take  the array and make pos and neg and zero then we take loop and compare each element to > 0 pos+ and <0 neg++ and ==0 then zero++ */