//Check if all elements in an array are unique

public class level2q5 {

    public static void main(String args[]) {
        int arr[] = {78, 85, 96, 584, 55, 55, 55, 55, 55};
        boolean bool = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == arr[i++]) {
                bool = true;
                break;
            }
        }
          if(bool) {System.out.println("the array all elements are not unique ");}
          else System.out.println(" array all elements are unique ");
    }
}
/*
explanation 
 */
