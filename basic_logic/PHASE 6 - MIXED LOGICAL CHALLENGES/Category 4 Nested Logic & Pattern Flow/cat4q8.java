//Print Pascal’s triangle up to N rows.
import java.util.ArrayList;
import java.util.Scanner;

public class cat4q8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second = new ArrayList<>();

        for(int i = 0; i<n1; i++){
            if(i == 0){
                first.add(1);
                System.out.println(first);
            }else if(i == 1){
                second.clear();
                second.addAll(first);
                first.add(1);
                System.out.println(first);
            }else {
                second.clear();
                second.addAll(first);
                for(int k = 0; k<first.size(); k++){
                    if(k == 0){
                        first.set(0,second.get(k));
                    }
                    else {
                    int left  = second.get(k-1);
                    int current = second.get(k);
                    first.set(k, left+current);}
                }
                first.add(second.get(second.size() - 1));
                System.out.println(first);
            }
        }
    }
}

/*
explanation
first we take n form the user and then make two array 
then we run the loop in that if it i == 0 we add into the first array number 1 and if i == 1 we make second and give the copy of first and then add the 1 in first as well and then print 
and then if it is not 0 or 1 
first we make the second clear 
then add the first into the second 
then run the loop till first size 
in that if k = 0 meaning the first pos we add second first pos into the first first pos 
then if it is not first pos then we take it's left and current sum them and set that value at kth pos so it goes till first.size then after the loop we add one more item into the first one and that is second last pos we add to the first last and print 


*/