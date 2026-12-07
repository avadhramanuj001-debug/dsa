//Print an Increasing Triangle of Stars
public class level4q5 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i <= n; i++) {
            // for next line and in one line how many star should print
            for (int j = 0; j < i; j++) {
               // to print the star in one line 
                 System.out.print("*");
            }
            System.out.println();
        } 
    }
}
/*
explanation
first we take n form the user the 
the outer loop goes form 0 to then number and also give the inner loop number in one line how many star should print 
the inner loop will go from 0 to i so one line only print the numbers of star the i have
and outer loop next line 

*/
