//Find the count of prime numbers in the array.

public class level2q8 {
    public static void main(String args[]) {
        int arr[] = {7, 1 ,-7, 7, 78,90};
        int count = 0;
        for (int idx = 0; idx < arr.length; idx++) {

            if(arr[idx] > 0){
            if(isprime(arr[idx])) {
                count++;
            } 
        }           
        }
        System.out.println(count);
    }

    private static boolean isprime(int i){
        boolean bool = false;
        int divider[] = new int[i+1];
        int n = 0;
        for (int j = 1; j <= i; j++) {
            if(i % j == 0){
                divider[n] = j;
                n++;
            }
        }
            if(divider[0] == 1 && divider[1] == i){
                bool = true;
            }
            return bool;
        }
        
    } 

/*
explanation 
first we make one array 
then one count 
then we run the loop form 0 to arr.length

in that first we check if the element is grater > 0 if yes 
then we check if element is prime and for that we make function  and call that 
in that function  we take bool and new array that will store all the divider and n = 0 that will be index of array 
then we run the loop form1 to  i that is element of that array or number we need to check then in loop we see how many number and or can divider that i if it can we store them in divider array 

then after the loop we check if divider[0] = 1 and divider[1] == i the number if self if yes then we change bool = true and return bool 
so in main loop if becomes true and count + 1  by one */