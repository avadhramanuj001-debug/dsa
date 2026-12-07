//Print Numbers in an Increasing Sequence (1, 12, 123, 1234, 12345)    
public class level4q11 {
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