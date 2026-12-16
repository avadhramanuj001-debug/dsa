//Input an element x — check if it exists in the array
import java.util.Scanner;

public class level2q1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {12, 23 ,55, 32, 66, 89};
        int n1 = sc.nextInt(); // element x 

        boolean bool = false; 
        for(int onee : arr){
          if(onee == n1) bool = true;
        }
        if(bool) System.out.println(" yes it exit");
        else System.out.println(" no it's does not  exit");
    }
}
/*
explanation 
we take the array and then take the one element form the n1 as well 
the we take boolean bool = false 
and then we run a for loop to check if the element is present in the array or not
if it then we make bool true 

and after that loop end we check if(bool) that is if true then print yes it exit 
else print no it's does not exit
*/