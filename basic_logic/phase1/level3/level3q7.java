//Check if an amount can be evenly divided into 2000, 500, and 100 currency notes.
package basic_logic.phase1.level3;

public class level3q7{
 public static void main(String args[]){
    int amount = 500; 
    
    if(amount <= 0){
        System.out.println("invalid input ");
    }
    else if(amount %100 == 0){
        System.out.println("yes");
    }else{
        System.out.println("no");
    }
 }   
}
// there differnt but i did in shore 