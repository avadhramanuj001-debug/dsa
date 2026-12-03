// Take a year and print the corresponding century (e.g., “19th century”, “20th century”)
import java.util.Scanner;

public class level5q10 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        //    if(year >= 1 && year <= 100){
            //     System.out.println("1st Century");
            //    }
            //    else if(year >=101 && year <=200) System.out.println("2nd Century");
            //    else if(year >=201 && year <=300) System.out.println("3rd Century");
            //    else if(year >=301 && year <=400) System.out.println("4th Century");
            //    else if(year >=401 && year <=500) System.out.println("5th Century");
            //    else if(year >=501 && year <=600) System.out.println("6th Century");
            //    else if(year >=601 && year <=700) System.out.println("7th Century");
            //    else if(year >=701 && year <=800) System.out.println("8th Century");
            //    else if(year >=801 && year <=900) System.out.println("9th Century");
            //    else if(year >=901 && year <=1000) System.out.println("10th Century");
            //    else if(year >=1001 && year <=1100) System.out.println("11th Century");
            //    else if(year >=1101 && year <=1200) System.out.println("12th Century");
            //    else if(year >=1201 && year <=1300) System.out.println("13th Century");
            //    else if(year >=1301 && year <=1400) System.out.println("14th Century");
    //    else if(year >=1401 && year <=1500) System.out.println("15th Century");
    //    else if(year >=1501 && year <=1600) System.out.println("16th Century");
    //    else if(year >=1601 && year <=1700) System.out.println("17th Century");
    //    else if(year >=1701 && year <=1800) System.out.println("18th Century");
    //    else if(year >=1801 && year <=1900) System.out.println("19th Century");
    //    else if(year >=1901 && year <=2000) System.out.println("20th Century");
    //    else if(year >=2001 && year <=2100) System.out.println("21st Century");
    //    else {
        //     System.out.println(" wrong input ");
        //    }
        
        
        // this was my approch then i search can we get century in java calendar and then i find this methode 
        
         int century = (year + 99)/100;
        System.out.println( century +"th Century");
        
    }
}