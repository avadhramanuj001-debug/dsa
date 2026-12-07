/*1
2 3
4 5 6 
7 8 9 0
1 2 3 4 5
6 7 8 9 0 1 
2 3 4 5 6 7 8  */
public class level4q14 {
    public static void main(String[] args) {
        int n = 7;
        int value = 0;  
        for(int i = 1; i<=n; i++){
            for(int j=1; j<=i; j++){
                value++;
                if(value > 9){
                    value = 0;
                    //value = value % 10;
                }
                System.out.print(value + " ");
              
            }
            System.out.println();
        }
    }
}
// // the condition should be place is also every important like where is the condition is given and does it do what is suppose to do
// in here if condition we apply the CONDITION before the value++ it printing 10 and start working after the 10 and the reason is simple when 9 comes it smaller then after the if the become plus so the condition apply but the thing is changing after so that the why it important
/* this the pervious code 
public class level4q14 {
    public static void main(String[] args) {
        int n = 7;
        int value = 0;  
        for(int i = 1; i<=n; i++){
            for(int j=1; j<=i; j++){
                if(value >= 10){ // her if 9 come that is less then 10 it goes not go in side 
                    value = 0;
                }
                value++; then here it become 9 to 10 
               System.out.print(value + " "); here it print so that why we are not getting the 10 number as 0 
            }
            System.out.println();
        }
    }
}
 */   

/*
explanation
first we take how many lines we need to print and then value = 0  we do 
the first loop for line goes form i to n
second loop goes form j = 1 to i meaning how much number should go in one lin 
then for number  bigger then 10 we will apply the condition that is if value > 10 then it should be became  value = 0 then start again form the 0 
 */