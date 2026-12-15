//reverse a number recursively
import java.util.Scanner;

public class level2q2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n = Math.abs(n1);
        System.out.println(getthenumber(n , 0));
    }
    public static int getthenumber(int n, int number){
         if(n <= 0) return number;
         int n1 = n % 10;
         number = numberersenumber(n1 , number);
         return getthenumber(n/10 ,number);
    }
    public static int  numberersenumber(int n , int rev) {
        rev = (rev*10) + n;
        return rev;
    }
}

/*
explanation 
first in main method we take number n1 and make it absolute so it does not became wrong for mins 
then we call the getthenumber in that we take n and number as  0

in that getthenumber  the base case is <= 0 if that we return number
if not first n1 = n % 10; so it take the last digit then in number = we call numbernumber(we give one digit that we get and also the number that is in first call is 0 

then in that function numbernumber  so do is take rev = 0 so 0*10 + that one digit we get  and use that in rev and return rev 

then again to the geetthenumber  function we give that in that number  = now it the last digit multpie by 10 it there and now we calling the function again but this time number is change 

now in the next call  number  run again and call the digit is next and numbernumber in that also number also change so when numbernumber called now it becoue 100 or 3 digt number wiht one extra like that 
 */