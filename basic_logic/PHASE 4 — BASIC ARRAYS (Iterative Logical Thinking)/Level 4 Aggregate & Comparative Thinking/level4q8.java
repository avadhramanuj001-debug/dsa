//Find element-wise product of two arrays.

public class level4q8 {
      public static void main(String args[]) {
        int arr[] = {45, 46};
        int arr2[] = {12 , 45};
        
        if(arr.length == arr2.length){
        for(int i = 0; i<arr.length; i++){
            System.out.println("the product  of this index " + i + " is this " + (arr[i] * arr2[i]));
        }
    }
    else {
        if(arr.length > arr2.length){
            int min = arr2.length;
            int max = arr.length;
            for(int i = 0; i<min; i++){
            System.out.println("the product of this index " + i + " is this " + (arr[i] *arr2[i]));}
            for(int i = min; i <max;  i++){
              System.out.println("index " + i + "has no pair, value is" +arr[i]);
            }
        }
        else{
             int min = arr.length;
            int max = arr2.length;
            for(int i = 0; i<min; i++){
            System.out.println("the product of this index " + i + " is this " + (arr[i] * arr2[i]));}
            for(int i = min; i <max;  i++){
               System.out.println("index " + i + " has no pair, value is" +arr2[i]);
            }
        }
    }
    }
}

/*
explanation 
this the same as the sum one just now we are doing to for the product  */