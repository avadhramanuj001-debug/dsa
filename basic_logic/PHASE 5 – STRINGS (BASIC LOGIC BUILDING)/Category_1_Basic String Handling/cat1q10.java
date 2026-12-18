//Check whether the string is empty or not

import java.util.Scanner;

public class cat1q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        if (n1.isEmpty()) {
            System.out.println("the string is empty ");
        } else {
            System.out.println("it not empty");
        }
    }
}
/*
explanation
we use isempty() to check if string is empty or not  */
