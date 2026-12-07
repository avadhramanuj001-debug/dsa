//Print Square of Stars (n x n Stars)

public class level4q4 {

    public static void main(String[] args) {
        int n = 3;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

}

/*
explanation
first we take the outer loop for making  how many line will be need 
then in inner loop for how many star we need 
and for the next line we use println inside the outer loop
*/
