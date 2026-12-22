//Print characters that are common in two strings.
import java.util.ArrayList;
import java.util.Scanner;

public class cat5q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        String n2 = sc.nextLine();
        
        char[] ch1 = n1.toCharArray(); 
        char[] ch2 = n2.toCharArray(); 

         ArrayList<Character> chu = new ArrayList<>();
        
        for (int i = 0; i < ch1.length; i++) {
            for (int k = 0; k < ch2.length; k++) {
                if (ch1[i] == ch2[k] && ch1[i] != ' ') {
                    chu.add(ch1[i]);
                }
            }
        }
        for (int i = 0; i < chu.size(); i++) {
            boolean bool = false;
            for (int j = 0; j < i; j++) {
                if (chu.get(i).equals(chu.get(j))) {
                    bool = true;
                    break;
                }
            }
        
            if (!bool) {
                System.out.println("this are  the command character " + chu.get(i));
            }
        }
        }       
    }
/*
explanation
we take the strings then get their characters and one array when we find the common we store that characters in the array is space is not stored 

then we print the common characters but only once even if it come twice we print only once that is character are common 
*/