//Take an alphabet character and check if it lies between ‘a’ and ‘m’ or ‘n’ and ‘z’.
package basic_logic.phase1.level2;
public class level2q8 {
    public static void main(String args[]){
        char alp = '2';
            if(alp >= 'a' && alp <= 'm'){
                System.out.println("is lies between a and m ");
            }else if (alp >='n' && alp<='z'){
                System.out.println(" the charcter lies between n and z");
            } 
         else
                {
                System.out.println("there something wrong  in the input ");
            }
    }
}
// in java a to z or A to Z is stored in asciil code vaule so we can compare them like number and that still work this is the reason it work  