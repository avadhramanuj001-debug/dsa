//Print the sum of all even numbers up to n

import java.util.Scanner;

public class level1q7 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int temp = 0;
        for (int i = 1; i<=n1; i++) {
            if(i % 2 == 0){
                temp = i + temp;
                
            }
        }
        System.out.println("the sum of all even number up to this number is   " + n1 + " is this "+ temp);
    }
}
// till now it going go dry run does help when you know what are you doing 