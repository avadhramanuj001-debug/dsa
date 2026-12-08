/*
A
BCD
EFGHI
JKLMNOP
QRSTUVWXY */   
public class level4q19 {
    public static void main(String[] args) {
        int n = 5;
        char ch ='A';
        for(int i=1;  i<=n; i++){
            //print leading spaces for alignment
           for(int j=i; j<=n; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=(2*i-1); j++){
                System.out.print(ch);
                ch++;
            }
        System.out.println();
        }
    }
}


/*explanation
for n = 5 for the how many rows and ch = 'A'
first loop 1 to n for the how many rows need for printing 
then second loop that goes form i to n that is for the spacing like how may space and it does like ths
for j = i that meaning j =1 now that goes form n= that 5 so it print 5 space now for next loop it will go i = 2 so loop will start form 2 to 5 that will print 4 space 
and now ch print the 3rd loop is used  that start form 1 and goes like 2*i-1 meaning only print at add number and then print ch and then ch ++ 

at then end println for next line */