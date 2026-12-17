//Find elements that are in one array but not in the other.

public class level4q5 {

    public static void main(String args[]) {
        int arr[] = {0, 5};
        int arr2[] = {1, 0};
        int n = 0;
        boolean bool = false;
        int arr3[] = new int[arr.length + arr2.length];

        for (int idx = 0; idx < arr.length; idx++) {
            bool = false;
            for (int j = 0; j < arr2.length; j++) {
                if (arr[idx] == arr2[j]) {
                    bool = true;
                }
            }
            if (bool) {} 
            else {
                arr3[n] = arr[idx];
                n++;
            }
        }
        int n1 = n;

        for (int idx = 0; idx < arr2.length; idx++) {
            bool = false;
            for (int j = 0; j < arr.length; j++) {
                if (arr2[idx] == arr[j]) {
                    bool = true;
                }
            }
            if (bool) {} else {
                arr3[n1] = arr2[idx];
                n1++;
            }
        }
        for (int i = 0; i < n1; i++) {

            System.out.println(arr3[i]);

        }

    }
}


/*
explanation
first we make 2 arrays then we make the 3rd array with length of the both the array combine 
the we run the loop for array1 first loop goes form 0 to arr.length then we set the bool = false 
then we run the second j = 0 and j<arr2.length this will check all the element of array 2 and find only in array 1 if the element are in array one we will set the bool = true then after the loop ends meaning we have seach the entire array 2 for the element and if we did not found anything then bool = flase and if we found the bool = true and then we give one condition is that if bool = ture do not print anything and else take the element and store in array 3 and make index of rray + by 1 
thne same thing for second array we seach the first one find the ones that are not in array 2 and print and for this we use n 1 = n 
and then print it 
 */