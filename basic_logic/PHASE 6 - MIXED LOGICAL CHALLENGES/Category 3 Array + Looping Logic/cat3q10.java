//Find the sum of all elements at odd indices.

public class cat3q10 {
    public static void main(String args[]) {
         int sum = 0;
        int n1 [] = {1,2,3,44,5,6,7};
        
        for (int idx = 0; idx < n1.length; idx++) {
           if(idx % 2 != 0){
          sum = sum + n1[idx];
           }
            
        }System.out.println(sum);
    }
}
/*
explanation
we take the sum and array and then we check the idex number if it odd then take there number and add into the sum   */
