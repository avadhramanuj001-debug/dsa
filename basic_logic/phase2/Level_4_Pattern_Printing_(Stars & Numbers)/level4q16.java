/*A
B C
D E F
G H I J
K L M N O  */   
public class level4q16 {
    public static void main(String[] args) {
        int n = 5;
        char ch = 'A';
        for (int i = 1; i<=n; i++) {
            for(int j=1; j<=i; j++){
                System.out.print(ch + "   ");
                ch++;
            }
            System.out.println();
        }

    } 
}
/*explanation
char ch = 'A' we take this and for printing the characters 
for the first loop it goes form 1 to n and in next loop it goes for j = 1 to i to print the number in side the line 
first we print the characters ch then we make the ch++ that make the ch goes inside the value more  
*/