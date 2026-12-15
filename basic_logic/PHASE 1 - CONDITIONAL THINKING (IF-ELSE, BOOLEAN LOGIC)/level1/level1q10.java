package basic_logic.phase1.level1;

//Take a character and check whether it’s uppercase, lowercase, a digit, or a special character.

public class level1q10 {
    public static void main(String args[]){
        char ch = ' ';

        if(Character.isUpperCase(ch)){
            System.out.println("the character is upppercase " + ch);
        }
        else if(Character.isLowerCase(ch)){
            System.out.println("the character is lowercase " + ch);
        }
        else if(Character.isDigit(ch)){
            System.out.println("the character is Digit " + ch);
        }
        else{
            System.out.println("the character is special symbol  " + ch);
        }
    }
}
