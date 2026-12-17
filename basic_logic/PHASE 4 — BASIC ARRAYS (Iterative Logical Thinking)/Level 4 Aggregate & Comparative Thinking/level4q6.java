

public class level4q6 {

    public static void main(String[] args) {

        int arr[] = {2, 2, 2, 5};
        int arr2[] = {85,  2, 1};
        int arr3[] = new int[arr.length+arr2.length];

        int count = 0;

        // for (int a : arr) {
        //     for (int b : arr2) {
        //         if (a == b) {
        //             count++;
        //         }
        //     }
        // }
       boolean bool = false;
        for (int i = 0; i <arr.length; i++) {
              bool = false;
            for(int j = 0 ; j<arr2.length; j++){
                if(arr[i] == arr2[j]){
                   bool = true;
                }
            }
            if(bool) {
                arr3[count] = arr[i];
                count++;
            }
        }
        int n = count;
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
            if(arr3[i] == arr3[j]){
                count--;
                break;
            }
            }
        }

        System.out.println("count = " +count);
    }
}
/*
explanation 
first make 3 array and then int count = 0 

then we make the bool = flase and take all the element that common and store them arr3 
then we run the arr3 and see which are comeing again again and which time we remove -1 form count and then print 


*/