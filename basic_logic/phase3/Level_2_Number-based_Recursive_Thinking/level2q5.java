//Find GCD (HCF) of two numbers using Euclid’s algorithm recursively.
import java.util.Scanner;

public class level2q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int biggy = 0;
        int smally = 0;
        if(n1 == n2 ) {System.out.println(" the hcf is " +n1);}
        else if(n1 > n2) {
             biggy = Math.abs(n1);
             smally = Math.abs(n2);
             System.out.println(GCD(biggy,smally));
        }else{
             biggy = Math.abs(n2);
             smally = Math.abs(n1);
             System.out.println(GCD(biggy,smally));
        }
    }
    public static int GCD(int big , int small) {

        if(small == 0) return big;
        if(big % small == 0) return small;
         
        int old_small = small;
        small = big % small;
        big = old_small;
        return GCD(big,small);        
    }
}

/*
explanation
in main method first we do we set our big and small number no matter what order the user give we will make big and small like and also remove mins and equal number as well and the call the GCD  function

then in function 
the base case that is there reminder 0 then we will stop if no then we call again and again 
and also small == 0 we return the big number that is not zero 
and in normal first we store our small then do big % small that give the reminder and we store that in small and and in big we store the old small number can with this two we call the function again it it to base case  
*/