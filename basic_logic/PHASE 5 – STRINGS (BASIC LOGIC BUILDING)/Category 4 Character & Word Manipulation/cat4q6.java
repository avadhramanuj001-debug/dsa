//Remove duplicate characters from a string.
import java.util.Scanner;

public class cat4q6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        // int [] arr = new int[n1.length()];
        // int count = 0;

        // for (int idx = 0; idx < n1.length(); idx++) {
        //     char ch = n1.charAt(idx);
        //        for (int i = 0; i < n1.length(); i++) {
        //            if(ch == n1.charAt(i)){
        //             count++;
        //            }
        //        }
        //        arr[idx] = count;
        //        count = 0;
        // }
       
         StringBuilder sb = new StringBuilder();
        for(int i = 0; i<n1.length(); i++){
            boolean bool = false;
            for (int j = 0; j < i; j++) {
                if(n1.charAt(i) == n1.charAt(j)){
                    bool = true;
                    break;
                }                            
                }
                if(!bool){
                    sb.append(n1.charAt(i));
                }
        }
        System.out.println(sb);
        
    }
}