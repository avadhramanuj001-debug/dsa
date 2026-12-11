//Print numbers between 1–100 whose digits add up to a multiple of 3

public class level5q4 {
    public static void main(String args[]) {
        for(int i = 1; i <=100; i++)  if(checking(i)) System.out.println(i);
    }
public static boolean  checking(int number) {
    boolean  bool = false;
    int value = number;
    int sum = 0;
    while(value > 0){
        int v2 = value % 10;
        sum = sum + v2;
        value /= 10;
    }
    if(sum % 3 == 0){
        bool = true;
    }
    return  bool;
}
}

/*
explanation 
first loop that run form 1 to 100 
in that we have if condition in that we use the function 
in that function first we use are old method for the digit till value > 0 new variable  = value % 10 and value became value/10; 
and we use the sum to add up all this value 
the check if it ='s multiple of 3 or not if yes we said and our loop print if not nothing happens  
*/