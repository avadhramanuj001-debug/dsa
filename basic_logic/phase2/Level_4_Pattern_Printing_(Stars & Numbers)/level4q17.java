/*
A
BB
CCC
DDDD
EEEEE */
public class level4q17 {
    public static void main(String[] args) {
        int n = 5;
        char ch = 'A';
        for(int i =1; i<=n; i++){
            for(int j = 1; j<=i; j++){
                System.out.print(ch + " ");
            }
            ch++;
            System.out.println();
        }
    }
}

/*explanation 
char ch = 'A' is for print the alphabets 
first loop goes form i to n meaning seeing the lines in row wise 
second loop goes form 1 to i in side the row what print 
so we print the ch in second loop 
and update ch++ in  first loop outer loop so in one line only the ch at the time print nothing new 
and then ch++
and sout for line new line    */