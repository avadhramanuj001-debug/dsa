// Print all pairs in an array whose sum equals a given number

public class cat4q2 {

    public static void main(String args[]) {
        int n1[] = {11, 2, 4, 5, 6, 7, 89,7};
        int k = 14;

        for (int i = 0; i < n1.length; i++) {
            for (int idx = i; idx < n1.length; idx++) {
                if(idx == i){ 
                }else {
                int sum = n1[i] + n1[idx];
                if (sum == k) {
                    System.out.println("the pair is " + n1[i] + " and  " + n1[idx]);
                }}
            }
        }
    }
}

/*
explanation
first we take the array and k number and then we run the loop and second loop as well we compare each element sum with our number and if need it we print it 
*/