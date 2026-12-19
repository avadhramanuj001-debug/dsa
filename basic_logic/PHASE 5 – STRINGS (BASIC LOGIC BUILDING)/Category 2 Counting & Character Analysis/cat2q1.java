//Count how many vowels and consonants are in a string

import java.util.Scanner;

public class cat2q1 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char arr[] = {'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};
        int countv = 0;
        int countc = 0;

        for (int i = 0; i < str.length(); i++) {
            boolean bool = false;
            for (int idx = 0; idx < arr.length; idx++) {
                if (str.charAt(i) == arr[idx]){
                    countv++;
                    bool = true;
                    break;
                }
            }
            if(!bool){
            if(str.charAt(i) >= 'a' && str.charAt(i) <='z' || str.charAt(i) >= 'A' && str.charAt(i) <= 'Z'){
                    countc++;
                    
                  }
                }
        }
        System.out.println(countc + " " + countv);
    }
}

/*
explanation
first we take string and then make the array of vowel then make the counter for vowel and normal then we run the loop for each character and then we first check if it is vowel the if it not value it it not vowel then  bool is false and our condition is !bool make it true and run the if in that we check if it is  come under a to z or A to Z then make countc++  */