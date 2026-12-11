/*
1  
121  
12321  
1234321  
123454321*/
public class level4q21 {

    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            
            for (int j = i; j < n; j++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int k = i - 1; k >= 1; k--) {
                System.out.print(k);
            }
            System.out.println();
        }
    }
}

/*
explanation 
first loop goes form 1 to n 
the inner loop that print the line till maximum like if the second line then maximum is 2 
the second inner loop that start with k = i-1 and go it 1 and each time it goes mins 1 each time and it print so for first it print nothing because CONDITION is false so it never run then for the second line 2-1 that 1 and it goes only print the 1 number 
like that 
for the space we do we we take the j = i and run till it low the < n and it print the space like that 
and the last line is for the next line 
 */
