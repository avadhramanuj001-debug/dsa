//Capitalize the first letter of each word.
import java.util.Scanner;

public class cat5q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
       String str = sc.nextLine();
       StringBuilder sb = new StringBuilder();
       for(String words: str.split("\\s+")){
          for (int idx = 0; idx < words.length(); idx++) {
              char ch = words.charAt(idx);
              if(idx == 0){
                ch = Character.toUpperCase(ch);
                sb.append(ch);
              }else {
              sb.append(ch);
            }              
          }
            System.out.print(sb + " ");
           sb.setLength(0);
       }
     
    }
}
/*
explanation
first we make the string the string builder and then we run the loop to get the words then we run one more loop to get the character then if it character 0 is make it upper other wise normal as it is   */