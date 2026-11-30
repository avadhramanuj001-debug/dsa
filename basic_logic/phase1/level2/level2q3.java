//Take marks (0–100) and print the corresponding grade (A/B/C/D/F)

package basic_logic.phase1.level2;

public class level2q3 {
    
    public static void main(String[]args){
        
        int marks = 90;
        
    if(marks > 100 || marks < 0 ){
        System.out.println("Invalid marks");
    }
    else if(marks <33){
        System.out.println("F");
    }
    else if(marks >= 33 && marks < 50){
        System.out.println("D");
    }
    else if(marks >= 50 && marks < 60){
        System.out.println("C");
    }
    else if(marks >= 60 && marks < 80){
        System.out.println("B");
    }
    else if(marks <=100){
        System.out.println("A");
    }
}
}