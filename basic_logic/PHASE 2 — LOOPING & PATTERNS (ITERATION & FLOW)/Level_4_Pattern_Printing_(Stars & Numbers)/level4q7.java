//Print Stars in Even Numbers (2, 4, 6, 8, 10)   
public class level4q7 {
    public static void main(String[] args) {
        int n = 10;
        for(int i = 1; i<=n; i++){
            //for the loop till where we need to run 
            if(i % 2 == 0){
                // to check if it even or not 
                for(int j = 0; j<i; j++){
                    // to print the star that many time then number that even is 
                    System.out.print("*");
                }
                // for the next line 
                 System.out.println();
            }
           
        }
    }
}

/*
explanation 
n the number till there loop will run
outer loop will run form 1 to the n 
then if CONDITION will be apply if it's even then inner loop will run 
the inner loop is form 0 to till i and print the * in line 
and then outside the loop in for the next line so star print on different line 

*/