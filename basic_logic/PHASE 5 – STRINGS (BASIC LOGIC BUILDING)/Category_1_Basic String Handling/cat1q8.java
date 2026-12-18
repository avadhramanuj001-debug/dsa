//Compare two strings lexicographically (like dictionary order)
import java.util.Scanner;

public class cat1q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = sc.nextLine();
        int re  = str.compareToIgnoreCase(str2);

        if(re > 0){
            System.out.println(" str2 is come first ");
        }
        else if(re < 0){
            System.out.println(" str1 is come first ");
        }
        else {
            System.out.println("both are equal");
        }
    }
}
/*
explanation
we take the two string and then we use comparetoIgonrecase this will compare both string like lexicographically and give the result if pos number string 2 comes first we 0 both are same and if neg the str1 comes first   */