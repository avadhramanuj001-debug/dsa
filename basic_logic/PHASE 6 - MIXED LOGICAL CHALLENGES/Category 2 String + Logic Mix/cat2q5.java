//Print characters that appear more than once (without map)
import java.util.Scanner;

public class cat2q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str  = sc.nextLine();
        char ch[] = str.toCharArray();
        int count = 0;

        for (int idx = 0; idx < ch.length; idx++) {
               for(int i = 0; i<ch.length; i++){
                   if(str.charAt(idx) == ch[i]){
                    count++;
                   }
               }
                boolean bool = false;
            for (int j = 0; j < idx; j++){
                if(ch[idx] == ch[j]) {bool = true; 
                break;                }
            }
           if(count > 1 && !bool){
            System.out.println(ch[idx]);
           }
           count = 0;
        }
    }
}
/*
explanation
first we make the string then take each character of that and add in array and count = 0
then we run the loop to take each character then in second loop we see form inside of that array to see how many time it appears and then after we check to see if it appear in the loop before and if it is the we will not print and the if not then we will print this because to print them only once no matter how many times it appear 

*/