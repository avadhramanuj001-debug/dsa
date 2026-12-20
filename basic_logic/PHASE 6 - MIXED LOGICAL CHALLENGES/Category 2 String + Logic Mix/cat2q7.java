//Toggle case for every alternate word in a sentence.

import java.util.Scanner;

public class cat2q7 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = sc.nextLine();
        String str2 = "";
        String str[] = n1.split("\\s+");
        for (int idx = 0; idx < str.length; idx++) {
            if ((idx + 1) % 2 == 0) {
                {
                    for (char ch : str[idx].toCharArray()) {
                        
                        if (Character.isLowerCase(ch)) {
                            ch = Character.toUpperCase(ch); 
                            str2 += ch;
                        }else if (Character.isUpperCase(ch)) {
                            ch = Character.toLowerCase(ch);
                            str2 += ch;
                        }else {
                            str2 += ch;
                        }
                    }
                }
            }
            else {
                str2 += str[idx];
            }
            System.out.print(str2 + " ");
            str2 = "";
        }

    }
}
/*
explanation
first we take the string and then one array string and then for loop  so each string if (idx + 1 ) % 2 == 0 so all even number only to in there if it then we see each character is convert lower to upper and upper to lower and else normal we will store in str2 an then in else also the same and and print word and make the string empty 



*/