//Print a square of stars recursively (n×n).
import java.util.Scanner;

public class level3q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        star(n1, 1);
    }
    private static void oneline(int n, int count ){
         if(count > n){
            return;
         }
         System.out.print("*");
         oneline(n, count+1);
    }
   
    public static void star(int n , int count ){
        if(count > n){
            return ;
        }
        oneline(n, 1);
        System.out.println();
        star(n,count+1);
    }

}

// i am doing the first question and this happen so i don;t know but i get the answer of 2nd question instead of first 

/*explanation
first we take n in this case meaning how many lines we need to print not the start right now 
then we call star and give n = number of line and counter to check if it done or not 

then we call star and in that the base case is when counter > n meaning 6 > 5 if we need 5 line and we need one less then >= will stop 
and other wise we do is call oneline what is do is it will print the star in line not in next line only in one line 
so in that we give them n that is how many star in one line should be and count to check if done or not 

then in oneline we do is the same base case if(count > n ) we stop meaning we are at the print all the star user has ask and if not then we print one star in using print so it only print one line not in next line each time so first we print one star then we call the function again but with one more count so we print the star again we do this till we get to count > n there we stop so get n star in line now this function end and this line given back to the star 

now in star after this line in function is println meaning whatever will write or print will come in next line so then we call star function again but this time count will + 1 so it will start print in next line and call oneline function again to print * in that line we do this till count > n is so it will print the square 

*/