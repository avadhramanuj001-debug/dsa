//Take a password string and check basic rules (length ≥ 8 and contains at least one digit)
package basic_logic.phase1.level4;

import java.util.Scanner;

public class level4q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = sc.nextLine();
        boolean is_have_digit = password.matches(".*\\d.*");
        if(password.length() < 8 ){
            System.out.println(" your password should be of 8 letters ");
        }else if(!is_have_digit){
            System.out.println("you need at least  one digit for making the password ");
        }else {
            System.out.println(" pass");
        }
    }
}
// some time if don't know all the syntax so using google or any there thing to know that  is ok but get your entire answer out of it is not ok 
