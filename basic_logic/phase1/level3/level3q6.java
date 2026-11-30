//Take coordinates (x, y) and determine which quadrant the point lies in.
package basic_logic.phase1.level3;

public class level3q6 {
    public static void main(String[] args){
        int x = 02; 
        int y = 10;

        if(x > 0 && y > 0){
            System.out.println("the point lies in the first quadrant");
        }else if(x < 0 && y > 0){
            System.out.println("the point lies in the second quadrant");
        }
        else if(x < 0 && y < 0){
            System.out.println("the point lies in the third quadrant");
        }
        else if(x > 0 && y < 0){
            System.out.println("the point lies in the fourth quadrant");
        }
        else if(x == 0 && y == 0){
            System.out.println("the point lies in the origin");
        }
        else if(x != 0 && y == 0){
            System.out.println("the point lies in the x axis");
        }
        else if(x == 0 && y != 0){
            System.out.println("the point lies in the y axis");
        }else {
            System.out.println(" something is wrong with the coordinates");
        }
    }
}
// some  time you need just little bit of translation to you guj  to understand the question and solve it.