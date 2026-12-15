//Print pattern of characters (A, AB, ABC, ...) recursively

public class level3q10 {
    public static void main(String args[]) {
       Character ch = 'A';
       int count = 1;
       printing(ch , count);
    }


    public static void oneline(Character ch , int count , int m ) {
        if(m > count){
            return;
        }
        System.out.print(ch);
        ch++;
        oneline(ch, count, m+1);
        
    }
    public static void printing(Character ch , int count) {
        if(count > 10){
            return;
        }
        oneline(ch , count, 1);
        System.out.println();
        printing(ch, count+1);
    }
}

/*
explanation 

first in main we have ch = " A and count = 1 then we call print 
in that count > 10 till here we run 
then we call one line to print character in one line till the count if count is one it will print A and if two then AB 
in that one line we also send m that 1 all time so it star form 1 to count the stop and in that it print ch and the ch ++ it does not affect the og ch because it is just copy and then we it stop 
the code comes back to the printing thing  then print one line next and call the printing function again but with count+1 is time */