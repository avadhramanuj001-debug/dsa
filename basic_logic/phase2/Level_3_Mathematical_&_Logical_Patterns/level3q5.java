//Find LCM of two numbers using loops.
import java.util.Scanner;

public class level3q5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println("the lcm of given numbers is this " +LCM(n1, n2));
    }
    
    public static int LCM(int n1, int n2){
        int bgn = 0;
        int otn = 0; 
        int lcm = 0;
        if(n1 > n2){
             bgn = n1;
             otn = n2;
        }else {
            bgn = n2;
            otn = n1;
        }
        int condition = bgn * otn;
         if(bgn == otn || bgn % otn == 0){
                lcm = bgn; 
            }else {
        for(int i = bgn; i <=condition; i++){
                if(i % bgn == 0){
                    if(i % otn == 0){
                        lcm = i;
                        break;
                    }
            }
        }
        }
        return lcm;
    }
}

// in this thing i learn is this that how you right which value = value is import  it imported  to know which number is coming first and which second like which number is receiving it and which giving it  
/*
int bgn = 0;
        int otn = 0; 
        int lcm = 0;
        if(n1 > n2){
             bgn = n1; here bgn that is zero is getting new number that n1 and n1 is n1 
             otn = n2;
        }else {
            bgn = n2;
            otn = n1;
        }
this work 
and this does not work only thing is how you write it 
int bgn = 0;
        int otn = 0; 
        int lcm = 0;
        if(n1 > n2){
             n1 = bgn; here n1 is getting new number that is zero and bgn is already is 0 so now both number are 0 and that reason  it imported  to know which number is coming first and which second like which number is receiving it and which giving it  
             n2 = otn;
        }else {
            n2 = bgn;
            n1 = otn;
        }
*/