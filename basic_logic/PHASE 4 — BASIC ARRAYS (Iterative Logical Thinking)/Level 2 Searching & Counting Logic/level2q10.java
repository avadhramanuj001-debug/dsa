//Count how many elements are perfect squares.

public class level2q10 {
    public static void main(String args[]) {
        int arr[] = {0, -9,1,16};
        int count = 0;
        
        for(int one : arr){
            for (int i = 0; i<=one; i++) {
                 if(i * i == one){
                    count++;
                 }
            }
        
        }
        System.out.println("this many elements are the perfect squares in this array " +count);
        
    }
}
/*
explanation
we made array and count = 0 
then we run for each loop and then inside that for each element we go from 0 to <=that number =is only here for if the number is 1 and  0 .that will not come in < so that why we have <= and then in side that if (i * i == one ) meaning any number form 0 to that element there multiple gives that element we make count++ that it  */