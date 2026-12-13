//Find nCr (Combination formula) recursively using Pascal’s relation

import java.util.Scanner;

public class level2q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        if( r > n) {System.out.println(" 0 ");}
        else {
        System.out.println(cnr(n ,r));}
    }


    private static int cnr(int n , int r){
        if(n == 0 || r == 0 || n == r) return 1;
        return cnr(n-1,r) + cnr(n-1,r-1);
    }
}

/*
explanation 
first in main method we take n and r and if (r > n ) we stop there and print and else we call our function cnr 

then in that cnr if n == 0 or r == 0 or n == r this where we stop and return 1 
and if this not the case then in return cnr(n-1, r)+ cnr(n-1 , r-1);
so we do this 

*/