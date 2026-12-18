//Find the sum of all elements except the largest and smallest

public class level5q6 {

    public static void main(String args[]) {
        int n[] = {};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int sum = 0;
        if (n.length > 1) {
            for (int a : n) {
                if (a > max) {
                    max = a;
                }
                if (a < min) {
                    min = a;
                }
                sum = sum + a;
            }
            sum = sum - max - min;
            System.out.println(sum);
        } else {

            if (n != null && n.length > 0) {
                System.out.println("the sum is 0 " );
            } else {
                System.out.println("Array is either null or empty.");
            }
        }

    }
}
/*
explanation 
first we get the max and min for the last question we need form there 
and then in this we get the sum and mins the min and max form there so we get all elements except the largest and smallest  */
