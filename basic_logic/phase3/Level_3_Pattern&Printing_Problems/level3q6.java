//Print reverse triangle pattern recursively
import java.util.Scanner;

public class level3q6 {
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

/*
explanation 
is the same as question 4  */