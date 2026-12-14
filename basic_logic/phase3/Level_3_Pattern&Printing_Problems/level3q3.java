//Print a triangle of stars recursively (top-down)
import java.util.Scanner;

public class level3q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        star(n1 ,1,0);   
    }

    private static void oneline(int m, int count){
        if(m > count){
            return;
        }
        System.out.print("*");
        oneline(m+1, count);
    }
    private static void star(int n, int count, int m){
        if(count > n){
            return;
        }
        oneline(m+1,count);
        System.out.println();
        star(n, count+1, 0);
    }
}

/*
explanation
in main method we have n = that is for how many lines we need and count to check and m for star to print 

then in star if (count > n) return or stop and then we call oneline(m+1 , count ) m stay at the zero + 1 make it 1 so it goes into the oneline 

in oneline (m > count) if not then print star in one line and then increse  m + 1  and check again

that how it work and give the return and the function come back to star 

then in star after that is for increasing star(n , count+1, 0) so count increase by one and stop  */