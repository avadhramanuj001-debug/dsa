//Check voting eligibility for a given age (18+).
package basic_logic.phase1.level2;

public class level2q6 {
    public static void main(String args[]){
        int age = 16;
        if(age >= 18 ){
            System.out.println("You are eligible to vote.");
        }else {
            System.out.println("You are not eligible to vote.");
        }
    }
}
// 18+ does include 18, so the condition should be age >= 18.