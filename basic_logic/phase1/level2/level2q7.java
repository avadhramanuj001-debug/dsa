//Take two numbers and determine whether both are even, both are odd, or one is even and one is odd.

package basic_logic.phase1.level2;

public class level2q7 {
    public static void main(String args[]){
        int n1= 0;
        int n2 = 0;
        if(n1 % 2 == 0 && n2 %2 == 0){
            System.out.println("both are even");
        }
        else if(n1 % 2 != 0 && n2 %2 != 0){
            System.out.println("both are odd");
        }else {
            System.out.println(" one is even and one is odd ");
        }
    }
}
