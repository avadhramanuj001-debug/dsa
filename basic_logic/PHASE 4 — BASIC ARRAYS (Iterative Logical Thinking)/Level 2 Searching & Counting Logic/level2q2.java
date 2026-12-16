//Count how many times a given element appears.

import java.util.Scanner;

public class level2q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[]  = {77, 89 , 45,55 ,55, 77, 88,99};
        int n1 = sc.nextInt();// give element 
        int count = 0;
        
        for(int onee:arr){
            if(n1 == onee) count++;
        }
        System.out.println(" this number appears this many times " +count);
    }
}

/*
explanation 
we use one n1 form the user and count = 0 and we make the array 

then run the loop and check if n1 == onee then count ++ if not then we skip 

the we write the sout and in that show many time given element appears */