//Check if the array is sorted in descending order
public class level5q2 {
    public static void main(String args[]) {
        int arr[] = {6,2,1,0};
        boolean bool = false;

        if (arr.length >= 2) {
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] >= arr[i + 1]) {
                    bool = true;
                } else {
                    bool = false;
                    break;
                }
            }
            if (bool) {
                System.out.println("yes descending order "); 
            }else {
                System.out.println(" it not in descending order ");
            }
        }
        else {
         System.out.println("yes descending order");
        }
    }
}

/*
explanation 
same as ascending but in this get goes form higher to lower and check it and print it  */