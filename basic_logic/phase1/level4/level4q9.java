//Take electricity units consumed and calculate the bill as per slabs (using if-else)
package basic_logic.phase1.level4;

import java.util.Scanner;
public class level4q9 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int units = sc.nextInt();
        // int leftover = units -  100;
        // int new_units = units- leftover;
        // System.out.println(new_units);
        // System.out.println(leftover);
        if(units >= 0 && units <= 100){
            int bill = units*4;
            System.out.println(bill);
        }else if(units >=101 && units<=200){
            int p1 = 100*4;
            int leftover = units -  100;
            int bill = (leftover*6) + p1;
            System.out.println(bill);
        }else if(units>200){
            int p1 = 100*4;
            int p2 = 100*6;
            int leftover = units - 200;
            int bill = (leftover*8)+p1+p2;
            System.out.println(bill); 
        }else {
            System.out.println(" invalid input ");
        }

}
}
//n two ways:
// • From a meter: \(\text{Units} = \text{Current Reading} - \text{Previous Reading}\).
// • From appliances: \(\text{Units} = \frac{\text{Power (Watts)} \times \text{Hours Used}}{1,000}\)
//• 0–100 units @ ₹4.00: \(100 \times ₹4.00 = ₹400\)
// • 101–200 units @ ₹6.00: \(100 \times ₹6.00 = ₹600\)
// • Above 200 units @ ₹8.00: \(0 \times ₹8.00 = ₹0\)
// • Energy Charge: \(₹400 + ₹600 = ₹1,000\)
