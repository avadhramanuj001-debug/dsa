//Print all numbers that are palindromes between 1–500

import java.util.Scanner;

public class level5q3 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 500; i++) {
            boolean checkd = palindrome(i);
            if (checkd) {
                System.out.println(i);
            }
        }

    }

    public static boolean palindrome(int num) {
        int value = num;
        int checked = 0;
        boolean pme = false;
        int arr[] = new int[3];
        int index = 0;
        while (value > 0) {
            arr[index] = value % 10;
            value = value / 10;
            index++;
        }
        for (int i = 0; i < index; i++) {
            checked = (checked * 10) + arr[i];
        }
        if (num == checked) {
            pme = true;
        }
        return pme;
    }
}

    // private static int palindromes(int num) {
    //     int print = 0;
    //     int yes_no = 0;
    //     int value = num;
    //     int[] ne = new int[3];
    //     int og_num = num;
    //     for (int i = 0; i < ne.length; i++) {
    //         if(og_num > 100) {ne[i] = og_num / 100; og_num = og_num % 100;}
    //         else if(og_num >= 10 ) {ne[i] = og_num /10;  og_num = og_num%10;}
    //         else ne[i] = og_num;
    //         System.out.println(ne[i]);
    //     }
    //     int[] cp_num = new int[3];
    //     while (value > 0) {
    //         if (value < 100) {
    //             if (value > 10) {
    //                 cp_num[print] = value / 10;
    //                 value = value / 10;
    //                 print++;
    //             } else {
    //                 cp_num[print] = value % 10;
    //                 value = value / 10;
    //             }
    //         } else {
    //             cp_num[print] = value / 100;
    //             value /= 10;
    //             print++;
    //         }
    //     }
    //     boolean arreqal = Arrays.equals(ne, cp_num);
    //     if (arreqal) {
    //         yes_no = num;
    //     }
    //     return yes_no;


// i am leaving this to so i can see what  different techniques i have used  what work and what did not 
// i only ask the google what can we convert array into the int and the thing it give lead to this answer 

/*
explanation 
first loop i =  1 to 500 in that we use function 
now in the function 
we have make 3 variable one is for true and false and one is for the i the number form og main one and one is for checking if the new number is matching the original one 
then we made the second loop that work it the value become less the 0 
in that loop we divide the value by % 10 take the last number and store in array 
then we make the array convert into the int 
but this method work only when all the number in the array is same like 1 , 2, ,3  we the number are 12. 2,3 it will not work i mean it work but properly give the answer 
and the if number match is make that true and go back the main function and if true then print other wise no print 

 */
