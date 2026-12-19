//Find the frequency of each character in a string (without using a map)

import java.util.Scanner;

public class cat2q4 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int arr[] = new int[128];

        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            int chr = ch;
            arr[chr] = arr[chr] + 1;
        }
       
        for (int idx = 0; idx < arr.length; idx++) {
             if(arr[idx] != 0){
                char ch = (char)idx;
                System.out.println(ch + " " + arr[idx]);
             }  
        }        
        }

    }


/*
explanation
first we take the string and then we make the array of 128 length 
then we run the loop and take each character and then we there ascii value and do that array in our array and add + 1 to it 
then for the print we skip the 0 one and only print no zero and also in char ch = (char) idx we do is convert idx to the char and then print the char and the their count  */