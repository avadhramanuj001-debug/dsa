//Count how many prime numbers are there in an array.

public class cat5q9 {

    public static void main(String args[]) {
        int count = 0;
        int n1[] = {1, 2, 456, 789, 665, 32, 12, 2,7};
        for (int elem : n1) {
            if (elem > 1) {
                if (isprime(elem)) {
                   count++;
                }
            }
        }
        System.out.println(count);
    }

    public static boolean isprime(int n) {
        if (n == 2) {
            return true;
        }
        boolean bool = true;
        for (int j = 2; j < n; j++) {
            if (n % j == 0) {
                bool = false;
                break;
            }
        }
        return bool;
    }

}
/*
explanation
first we take the count and then array and we run the loop and take each array if it's greater then 1 we run the function to check if is prime or not and how if n == 2 we make it true and if number is form 2 to less that number is divide by any of that then it's not prime number and return true or false 
*/
