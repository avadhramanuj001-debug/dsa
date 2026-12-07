//Print Repeated Numbers per Row (Same Number Repeated)
public class level4q12 {
    public static void main(String[] args) {
        int n = 5;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(i);
            }System.out.println();
        }
    }
}
/*explanation

first loop goes from i=1  to i = n and also used for give next line 

second goes for j = 1 to j=i  = because if 0 it will not print in the first line 

and in that we print i because we need the same number  and need in the same line 


*/