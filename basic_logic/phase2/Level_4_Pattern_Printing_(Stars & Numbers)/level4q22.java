

/*
* 
**
****
*****
****
***
**
* 
 */
public class level4q22 {

    public static void main(String[] args) {

        int n = 5;
        //upper half 
        for (int i = 1; i <n; i++) {
            for (int j = 1; j <= i; j++) {
                if(i == 3){
                    continue;
                }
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
for the upper half 
we start to i =1 to n = 5 but it run till only 4 not five so it run till 4 and print 4 star at the end 
for printing  we use j = 1 to j <= i so it print in line * to 4 * 
then for the second for lines is some just it goes til the 5 not stop at 4 
for star print we here we use j = n so in then the condition is it should be grater then i so it run then each time it goes minus 1 till the line which is 1 so it print 5 star then in next iteration it print 4 like that it print in revers order 
and last line in both loop upper and lower is for print the next line    */