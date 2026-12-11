

/*
    5  
   545  
  54345  
 5432345  
543212345 */
public class level4q25 {
    public static void main(String[] args) {
        int n = 5;
        int L = n;
        for (int i = 1; i <=n; i++) {

            for(int j = n; j>i; j--){
                System.out.print(" ");
            }
            for(int j = n; j>=L; j--){
                System.out.print(j);
            }
            for(int j = L+1; j<=n; j++){
                System.out.print(j);
            }
            L--;
            System.out.println();
        }
    }
    
}



// i need to take the question in more focus way to get the trick they want see like the pattern i miss and what it can be done 
/*
explanation
we have n = 5 and L = n 
outer loop goes form i = 1 to n 
then the inner loop one is for space that use j = n j <i j-- so it print n-i space for the each line  

then the second inner loop that is for the first half part it take j = n then goes till >= L then j++ so it print 
and the loop condition should change for each line at the end of outer loop we change the l to l --

and for the later part we use j = L+1 j<=n; j++ so it does not print 6th number and because of l change each time it goes from lower number to till n and now is that each line n-1 that where it start the second print like the 2dn line the lowest 4 so the next number that n+1 that should be print
the last line for next line 


*/

