//Check if one of two given numbers is a multiple of the other.

package basic_logic.phase1.level2;

public class level2q4 {
    public static void main(String args[]){
     int a1 = 0;
     int a2 = 5;
    if(a2 == 0){
        System.out.println("error" );
    }
    else if(a1 % a2 == 0 || a2 % a1 == 0){
        System.out.println("yes it multiple ");
    }
    else {
        System.out.println(" no ");
    }
    }
}
