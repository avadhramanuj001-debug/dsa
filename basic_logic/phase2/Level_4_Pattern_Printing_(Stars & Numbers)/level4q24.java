

/*
    *
   ***  
  *****  
 *******  
*********
 *******
  *****
   ***
    *
 */
public class level4q24 {
    public static void main(String[] args) {
        int n = 5;
        //upper part for the pattern 
        for(int i = 1; i<n; i++){
            for(int j = n; j>i;  j--){
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //lower part 
        for(int i = n; i>=1; i--){
            for(int j = n; j>i;  j--){
                System.out.print(" ");
            }
            for(int j=2*i-1; j>=1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}

/*
explanation 
for the upper part the first loop goes form 1 to n in there that is 5 line and then for the printing the star
we have second loop that goes form j = 1 to j < 2*i-1 this will print only the odd star not even ones
and last line is for space 

now for the space first start as 4 empty space and one filed by star so in total it was 5 space so in for that 
we use j = n to j>i j -- so each line goes down by 1 less empty space 
the same logic goes for both upper and lower part 



for the lower part the first loop  goes in revers the form n to 1   and for printing it goes form 
j = 2*i-1 to j =1 in j -- so it print the highest odd number for that n and then goes down 
and the last line is for the next line 
*/