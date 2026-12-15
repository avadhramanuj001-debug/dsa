//Print Stars in Odd Numbers (1, 3, 5, 7, 9)
public class level4q8 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i <= n; i++) {
            // till n number we will run the loop 
            for(int j = 0; j < 2*i+1; j++){
                // it made the limit as  odd number and print that many star
                   System.out.print("*");
            }
            //next line 
            System.out.println();
        }
    }
}
/*
explanation 
first loop goes from 1 to 5 so run 5 time 
second take j = 0 and for the make odd number like for 1 it give 3 so for the first it will print the 3 star 
so in here n = 5 meaning will be first 5 odd number that many star will be printed 
and after that is for next line 
*/