/*
*  
**  
***  
****  
*****  
*****  
****  
*** 
** 
* 
*/


public class level4q23 {
     public static void main(String[] args) {

        int n = 5;
        //upper half 
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <= i; j++) {
                
                System.out.print("*");
            }
            System.out.println();
        }
        //lower half 
         for (int i = 1; i <= n; i++){
         for (int j = n; j >=i; j--){
                System.out.print("*");

            }
        System.out.println();
        }
    }
}

/*
explanation 
this is mostly same as 22 only differnce is in both upper and lower we print till the 5 * so both contion start 1 and end 5 so each line goes form 1 to 5 in outer loop not inner loop inner loop for the upper goes from 1 to 5 and for lower goes from 5 to 1 
nothing new in this the this form 22th the question   */