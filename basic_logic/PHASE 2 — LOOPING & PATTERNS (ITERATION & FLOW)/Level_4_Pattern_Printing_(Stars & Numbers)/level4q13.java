/* 1 
2 3
4 5 6
7 8 9 10
11 12 13 14 15*/ 

public class level4q13 {
    public static void main(String[] args) {
        int n = 5;
        int val = 0;
        for(int i=1; i<=n; i++){

            for(int j=1; j<=i; j++){
                val ++;
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    
}

/*
explanation
we take new variable that is val = 0
first loop goes for i = 1 to n 
then second goes to  j=1 to the j=i 
and val become +1 and the loop will go till i so that many time the loop will run val is geting ++ 
and at the end for new line 

*/