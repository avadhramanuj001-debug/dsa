package basic_logic.phase1.level1;

//Take a character and check if it’s a vowel or consonant

public class level1q9 {

    public static void main(String args[]) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println(" enter the character ");
    //     String ch = sc.nextLine();

    
    
    // if(){
    //     System.err.println("the character is vowel");
    // }else{
    //     System.out.println("the character is consonant");
    // }
    // my mistake for this 
    
    char ch = 'a';
    char lower = Character.toLowerCase(ch);

    if(lower == 'a' || lower == 'e'  || lower =='i' || lower =='o' || lower =='u'){
    System.out.println(" is vowel");
    }else{
        System.out.println("is consonat ");
    }
    }
}
