//Find the difference between the largest and smallest element.

public class level5q5 {

    public static void main(String args[]) {
        int n[] = {-12, 23, 55, 6, 7, 8};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        
        for(int a : n){
            if(a > max) max = a;
            if(a < min) min = a;
        }
       
        System.out.println(max);
        System.out.println(min);
        
        System.out.println("this is the difference " + (max - min));
    }
}
/*
explanation
first we take one array 
then make the max = Integer.MIN_VALUE meaning the smallest value a int can hold and Integer.MAX_VALUE meaning  is the highest value a integer can hold 
then we go in to the loop and check each value and see if they are bigger the element if yes then we store that in max and then check if smaller then our smallest then we store that 
and the at the end for the difference we mins them from each other 
why we do the max and min so we can get the mins number as well   */