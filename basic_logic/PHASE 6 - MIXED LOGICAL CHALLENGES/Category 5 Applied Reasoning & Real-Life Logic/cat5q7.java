//Find common elements between two arrays.

import java.util.ArrayList;

public class cat5q7 {

    public static void main(String args[]) {
        int n1[] = {12, 3, 4, 5, 6, 7, 9};
        int n2[] = {1, 3, 4, 6, 7, 3, 6, 8};
        ArrayList<Integer> num = new ArrayList<>();

        for (int i = 0; i < n1.length; i++) {
            for (int k = 0; k < n2.length; k++) {
                if (n1[i] == n2[k]) {
                    num.add(n1[i]);
                }
            }
        }
        for (int i = 0; i < num.size(); i++) {
            boolean bool = false;
            for (int j = 0; j < i; j++) {
                if (num.get(i).equals(num.get(j))) {
                    bool = true;
                    break;
                }
            }
            if (!bool) {
                System.out.println("this are  the command elements " + num.get(i));
            }
        }
    }
}
/*
explanation
first we take the both array find the common element and store in array 3 and the we print the array 3 but only the number that appear once like even if the two or 3 times we show only one tim  */