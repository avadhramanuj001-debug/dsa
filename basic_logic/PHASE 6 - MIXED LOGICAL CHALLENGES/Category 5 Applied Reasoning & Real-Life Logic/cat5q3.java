//Validate a password (at least one uppercase, lowercase, digit, special char).
import java.util.Scanner;

public class cat5q3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8}$";
        String password = sc.next();
        boolean isvalid = password.matches(regex);

        if(isvalid){
            System.out.println("Password is strong and valid!");
        }else {
                System.out.println("password need to be have at least one uppercase, lowercase, digit, special char and length of that should be 8 ");
        }
        
    }
}
/*
explanation
we have string that have regex that is for password validate it should have minimum one uppercase, lowercase, digit, special char and the length of that should be 8
then we use the string matches  to match if password follow that rules or not if it s then we print it's strong and valid and if not the else part 
*/