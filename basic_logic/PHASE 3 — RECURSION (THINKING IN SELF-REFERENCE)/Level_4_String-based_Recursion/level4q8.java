//Print the string in reverse order recursively (without using loops)
 import java.util.Scanner;

public class level4q8 {
        public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String n1 = "cat";    
        //  for(int i = n1.length()-1; i>=0; i--){
        //       chr = n1.charAt(i);
        //        sub = String.valueOf(chr);
        //       sub2 += sub;
        //  }
        //  System.out.println(sub2);
         reverse_String(n1,0);
    }
   private static void reverse_String(String n1, int i){
    if( i == n1.length()) {return;}
     int n = n1.length()-1 - i;
     Character chr = n1.charAt(n);
     System.out.print(chr);
     reverse_String(n1,i+1);
   }

}

/*
explanation 
in this main method  we give string and call reverse_string with n1 and 0 
the we call the function 

if i == n1.legth() we stop 
if not then we take the n that is last position of the string last character 
and that character will be stored chr for temporalty and the print chr and the call again just by i+1 is change nothing else */
