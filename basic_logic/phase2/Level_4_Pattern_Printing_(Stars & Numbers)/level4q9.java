//Print a Centered Pyramid of Stars
public class level4q9 {
    public static void main(String[] args) {
        int n = 2;
        for(int i =0; i<n; i++){
            // for the next line 
            for(int k=n; k>i; k--){
                System.out.print(" ");
            }
            for(int j=0; j<2*i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=0; i<n; i++){
            for(int j = 0; j<n-i-1; j++){
                System.out.print(" ");
            }
            for(int j=0; j<2*i+1; j++ ){
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
}
/*
explanation 
first loop goes form 0 to n 
for space we use k that goes n to i stop before the n so it will n - 1 space 
and the star are in odd number that why we use odd star pattern 
 */