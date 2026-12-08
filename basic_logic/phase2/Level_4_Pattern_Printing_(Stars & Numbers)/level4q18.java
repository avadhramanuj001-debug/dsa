/*
A
A B C
A B C D
A B C D E  */

public class level4q18{
    public static void main(String[] args) {
        int n = 5;
        char ch = 'A';
        for(int i =1; i<=n; i++){
            for(int j =1 ;  j<=i; j++){
                System.out.print(ch + " ");
                ch++;
            }
            ch = 'A';
            System.out.println();
        }
    }
}

/*explanation 
char ch = 'A' is for print the alphabets 
first loop goes form i to n meaning seeing the lines in row wise 
second loop goes form 1 to i in side the row what print
in that we print the ch and also inside only we make ch ++ so it goes from  A B C D 
after that inside that outer loop we make ch = 'A' so inside the inner loop it can go and star form A 

and then next line for that println()
*/