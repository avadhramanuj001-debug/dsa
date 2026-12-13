//Print numbers from 1 to n using recursion

public class level1q1 {
    public static void main(String args[]) {
        int n = 3;
        printing_num(n);
        
    }
    public static void printing_num(int n){
    if( n == 1 ){
        System.out.println(n);
    }else {
        printing_num(n-1);
        System.out.println(n);
    }
    }
}

/*
explanation 
main calls the method with n. The method first checks the base case: if n is 1, it prints 1 and stops calling.

Otherwise, it calls itself with one less than n, and waits. This repeats until a call gets 1.

Then the waiting calls continue one by one, and each prints its own n. So the output goes from 1 up to n.

Each call has its own n. I must not change it before printing, because I still need it.
  */