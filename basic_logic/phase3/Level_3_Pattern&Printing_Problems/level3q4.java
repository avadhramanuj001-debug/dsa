//Print a triangle of stars recursively (bottom-up)
import java.util.Scanner;

public class level3q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        star(n1,1,0);
    }
    private static void oneline(int m, int count){
        if(m > count){
            return;
        }
        System.out.print("*");
        oneline(m+1, count);
    }
      
    
    private static void star(int n, int count , int m ){
         if(count > n){
            return;
        }
        star(n, count+1, 0);
        oneline(m+1,count);
        System.out.println();
    }
}
/*explanation
it same as the last one only differences is how we call the function like when we call the function for bottom to up first we need the five star one so it start form 5 then other call come so first 5 then 4 and 3 and 2 and 1 they are wait for 5 and when it come then continue so that how it work  
*/