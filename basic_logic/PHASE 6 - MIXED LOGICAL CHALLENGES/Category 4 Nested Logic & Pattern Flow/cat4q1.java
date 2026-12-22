//Print a multiplication table in a formatted grid (10x10).

public class cat4q1 {
    public static void main(String args[]) {
        for (int i = 1; i <=10; i++) {
             for(int j = 1; j<=10; j++){
                System.out.printf("%4d", (i*j) );
             }
             System.out.println();
        }
        
    }
}
/*
explanation
we use printf in here printf is for formatting and we %4d tell in it should leave min mum 4 character length in between to two number  */