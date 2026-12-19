//Check if two strings are the reverse of each other
import java.util.Scanner;

public class cat3q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        String n2 = sc.nextLine();

        String str = reverse(n1);
        if(str.equals(n2)){
            System.out.println("yes they are the reverse of each other ");
        }
        else {
            System.out.println("they are not the reverse of each other ");
        }
        
    }

     private static String reverse(String str){
        String str2 = ""; 
        for(int i = str.length()-1; i>=0; i--){
            char ch = str.charAt(i);
            str2 += ch; 
        }
        return str2;
    }
}
/*
explanation
first we make the two string and then we make the first string reverse then we compare with the second if both are equals then print yes and if else then print not the reverse  */