//Count how many elements are positive, negative, or zero.

public class level1q6 {
    public static void main(String args[]) {
        int arr[] = {0, -3, 89, 55};

        int neg = 0;
        int pos = 0;
        int zero = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) pos++;
            else if (arr[i] < 0) neg++;
            else zero++;
        }
        System.out.println("this many pos " + pos + "this many neg " + neg + "this many zeros " + zero);
    }
}

/*
explanation 
we take the array the we have the 3 neg and pos and zero 
and then we run the for loop and check if the number is greater then zero then pos++ and if else if the number is less the zero then  neg ++ and else zero++ 
and at the end we print all the number  
 */