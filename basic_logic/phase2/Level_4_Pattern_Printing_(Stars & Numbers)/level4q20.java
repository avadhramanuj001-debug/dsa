//same question as the level question 11 in this pdf only 
public class level4q20 {
     public static void main(String[] args) {
        int n = 5;
        for(int i = 1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}


/*explanation
first loop goes form i = 1 to i = n here that is 5 
the second loop goes form j = 1 to j = i and print j and till it become i in one line 
the last line is for next line thing  */