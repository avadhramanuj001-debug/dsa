//Print frequency of each digit in a number

import java.util.ArrayList;
import java.util.Scanner;

public class cat5q6 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();// take a number 
        int value = Math.abs(n1);

        if (value > 9) {
            int count = 0;
            ArrayList<Integer> num = new ArrayList<>();
            while (value > 0) {
                int digit = value % 10;
                num.add(digit);
                value = value / 10;
            }
            for (int i = 0; i < num.size(); i++) {
                  for(int k = 0; k < num.size(); k++ ){
                    if(num.get(i) == num.get(k)){
                      count++;
                    }
                    }
                     boolean bool = false;
                    for (int j = 0; j < i; j++) {
                    if (num.get(i) == num.get(j)) {
                        bool = true;
                        break;
                    }
                }
                if(!bool){
                    System.out.println("this is the number " +num.get(i) + "this many times it's appear " +count);
                }
                count = 0;
            }
        } else {
            System.out.println("the is only one digit number of it appear only one time 1 so the frequency of this  number  " + n1 + " is one ");
        }

    }
}

