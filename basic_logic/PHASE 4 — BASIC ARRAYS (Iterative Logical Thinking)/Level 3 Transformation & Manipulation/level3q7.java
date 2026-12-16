
public class level3q7 {

    public static void main(String args[]) {
        int arr[] = {1, 2, 3};
        int temp = 0;
        for (int idx = 0; idx < arr.length; idx++) {
            if (idx == 0) {
                temp = arr[idx];
            } 
            else {
                arr[idx - 1] = arr[idx];
            }
        }
        arr[arr.length-1] = temp;
        
        for (int a : arr) {
            System.out.println(a);
        }

    }
}
/*
explanation
first we make the array and then we make one temp that is stored the value of idx == 0 for temp for some time 
then in loop we run form 0 to arr.length and if idx == 0 we store the value in temp 
else we move by -1 position on all and if we did then first 0 will be lost 
and so after the loop at the last position we add the temp value so our last position get the first value 
and the print that 
*/