//Print a Right-Aligned Triangle of Stars   
public class level4q6 {
    public static void main(String[] args) {
        int n = 5;
        for(int i = 1; i<=n; i++){//for the next line and the star 
            for(int j = n; j>i; j--){
                // for printing the space 
                System.out.print(" ");
            }
            // for printing the star 
            for(int k = 0; k<i; k++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}

/*
explanation
we take n from the user 
our first loop i goes form 1 to n 
our second loop j goes n to i j-- and print the space before that 
5 - 1 = 4 that many space we need so n = 5 and i = 1 and we need this in line we need i star so the space that leave  behind is the space we need so that we take it form there 
and the other loop is print the star in side the line 
*/