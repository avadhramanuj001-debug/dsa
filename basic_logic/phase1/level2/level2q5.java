//Take the hour of the day (0–23) and print “Good Morning”, “Good Afternoon”, “Good Evening”, or “Good Night”.
package basic_logic.phase1.level2;
public class level2q5 {

    public static void meassage(int hour){
          // i am taking 0 as midnight and 12 as midday like afternoon 
        // and i starting from 5 in the morning 
        if(hour >=0  && hour < 5  || hour >= 20 && hour <= 23){
            System.out.println("good Night");
        }else if(hour >= 12 && hour <= 17){
            System.out.println("Good AfterNoon");
        }else if(hour > 17 && hour < 20){
            System.out.println("Good Evening");
        }else if(hour >= 5 && hour < 12){
            System.out.println("Good Morning");
        }
    }
    public static void main(String[] args){
        int hour; 
        for(int i = 0; i<=23; i ++){
           hour = i;
           meassage(hour);
        }
        
        // // i am taking 0 as midnight and 12 as midday like afternoon 
        // // and i starting from 5 in the morning 
        // if(hour >=0  && hour < 5  || hour >= 20 && hour <= 23){
        //     System.out.println("good Night");
        // }else if(hour >= 12 && hour <= 17){
        //     System.out.println("Good AfterNoon");
        // }else if(hour > 17 && hour < 20){
        //     System.out.println("Good Evening");
        // }else if(hour >= 5 && hour < 12){
        //     System.out.println("Good Morning");
        // }
    }
}
// in this we are taking the thing but i learn i need to think and dry run before with less speed like taking my time and think and then write the code in vs 
 
