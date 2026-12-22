//Count how many times a number appears consecutively in an array.

import java.util.ArrayList;

public class cat4q5 {

    public static void main(String args[]) {
        int arr[] = {1,1,1,1};
        ArrayList<Integer> count = new ArrayList<>();
        ArrayList<Integer> num = new ArrayList<>();
        for (int idx = 0; idx < arr.length; idx++) {
            if (idx == 0) {
                if (arr[idx] == arr[idx + 1]) {
                    num.add(arr[idx]);
                    count.add(1);
                }
            } else if (idx == arr.length - 1) {
                if (arr[idx] == arr[idx - 1]) {
                }
            } else if (arr[idx] == arr[idx - 1]) {
            } else if (arr[idx] != arr[idx - 1] && arr[idx] == arr[idx + 1]) {
                boolean bool = false;
                for (int i = 0; i < num.size(); i++) {
                    if (num.get(i) == arr[idx]) {
                        bool = true;
                        count.set(i, count.get(i) + 1);
                    }
                }
                if (!bool) {
                    num.add(arr[idx]);
                    count.add(1);
                }
            }
        }
         for (int i = 0; i < num.size(); i++) {
            System.out.println(num.get(i) + " -> " + count.get(i));
        }
    }
}
/*
explanation
first we make the array and then two more array 
then we run the loop if pos of index is 0 we only see the next number if it's same we add the number to num array and then with same idx of num we add 1 in count array 

else if that index is not 0 first we check the pervious index and this have the same number we do nothing and if the pervious and number is not the same and then we check the next number i mean next number at the next idex and if it is same then we run the loop for num list and see if this number already exit in there if it 's  then we set at the idex in count and replace the value  with new one just + 1 and if not in num then add in num and at the same idex add count 1 as well and the we print the num and count array after the loop end  
*/