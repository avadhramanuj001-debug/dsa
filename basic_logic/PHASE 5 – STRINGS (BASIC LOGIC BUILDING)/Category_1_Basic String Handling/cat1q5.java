    //Count how many characters (excluding spaces) are in the string
    import java.util.Scanner;

    public class cat1q5 {
        public static void main(String args[]) {
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();
            int c = 0;
            for (int i = 0; i < str.length(); i++) {
                if(str.charAt(i) != ' '){
                c++;
                }
            }
            System.out.println(c);
            
        }
    }
    /*
    explanation 
    first we take input then run the for loop till str.length and if it white space we do nothing and if it not then we make c++ and then after the loop print  */