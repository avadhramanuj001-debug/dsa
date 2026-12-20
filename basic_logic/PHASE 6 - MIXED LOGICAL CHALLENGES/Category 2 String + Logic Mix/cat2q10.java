//Remove duplicate words from a sentence
import java.util.Scanner;

public class cat2q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String  n1 = sc.nextLine();
        String words[] = n1.split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int idx = 0; idx < words.length; idx++) {
            boolean bool = false;
              for(int i = 0; i<idx; i++){
                if(words[idx].equals(words[i])){
                     bool = true;
                     break;
                }
              }
            if(!bool){
                sb.append(words[idx] + " ");
            } 
        }
        String str = sb.toString();
        System.out.println(str.trim());

        
    }
}