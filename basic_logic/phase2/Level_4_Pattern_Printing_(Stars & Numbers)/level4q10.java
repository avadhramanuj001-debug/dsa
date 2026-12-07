//Print Stars and Spaces Alternating (Stars and Blank Spaces)   
public class level4q10 {
public static void main(String[] args) {
    int n = 5;
    for(int i = 1; i<=n; i++){ 

        for(int j =0; j<n-i; j++){
                 System.out.print(" ");
        }
      for(int j=0; j<i-1; j++){
        System.out.print("* ");
    }
    System.out.println("*");
}

}
}

/*explanation
the first  loop which is for next line and also print the last star 
then there is second loop that give the first space and it work it give the space like staring space that goes form up to low 
then another loop that print *_  and space by this thing l-1 meaning line - 1 that many times *_ should printed in one line 
and last line in outer loop is for new line and at the end give * that on each loop  
*/