//Swap first and last words in a sentence.
import java.util.Scanner;

public class cat5q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count = 0;
        for (String words : str.split("\\s+")) {
            count++;
        }
       String arr[] = new String[count];
       int idex = 0;

       for (String words : str.split("\\s+")) {
           arr[idex] = words;
           idex++;
        }

        String wor = arr[0];
        arr[0] = arr[arr.length-1];
        arr[arr.length-1] = wor;

        String str_og = String.join(" ", arr);
        System.out.println(str_og);

        
    }
}
/*
explanation
first we make the string then count the words and make array of that size and the store the words in that then swap them and then join them and then print them  */