//Find HCF (GCD) of two numbers using loops.

import java.util.Scanner;

public class level3q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        //int hcf = GCD(n1, n2);
        System.out.println("the highest number is this " +GCD(n1, n2));
    }

    public static int GCD(int n1, int n2) {
        int a, b = 0;
        int hcf = 0;
        int value = 0;
        if (n1 > n2) {
            a = n2;
            b = n1;
        } else {
            a = n1;
            b = n2;
        }
        for(int i =1; i<=a; i++){
             if(a % i == 0){
                if(b % i == 0){
                    value = i;
                    if(value > hcf){  
                      hcf = value;
                    }else {
                        hcf = hcf;
                        
                    }
                }
             }
        }
        return hcf;
    }
}
//learning the main idea and then turning to step and then code will be much easier in the question you don't know the idea it self 