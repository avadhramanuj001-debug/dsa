//Compare two arrays — check if they are equal (same elements & order)

public class level4q1 {

    public static void main(String args[]) {
        int arr1[] = {1, 10, 234, 67, -9, 0};
        int arr2[] = {1, 10, 234, -9, 0};

        boolean bool = false;

        if(arr1.length == arr2.length){
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                bool = true;
                break;
            }
        }
        if (bool) {
            System.out.println("it not equal"); 
        }else {
            System.out.println("it  equal");
        }
    }
    else {
        System.out.println(" it never will be equal order matter");
    }
    }
}
/*
explanation
first we make two arrays 
then we check if both length is same if yes then we move frowned if not then we go direct to else and say that it can't be equal  and if yes the length is same the we run the for loop
form 0 to arr1.length and check if both array element are same or not in order like arr[0] should the same as arr2[0] same order and element the only it will pass the if and if it does not pass and goes into the if first bool will be come true and it will break the loop and and goes directly to other if else and say it is not equal and if it never goes into the if then after loop bool will be false and it will say it equal  

*/