//Print all prime numbers between 1 and 100

import java.util.Scanner;

public class level2q7 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 100; i++) {
          boolean hehh_hehhe = true;
          if(i == 1 ){
          }else if(i % 2 == 0 && i != 2){
          }else { 
            for(int j = 2 ; j < i; j++){
                if(i % j == 0){
                    hehh_hehhe = false;
                    //System.out.println(hehh_hehhe);
                }
          } 
          if(hehh_hehhe){
            System.out.println(i);
          }else{
          }
        }
    }
}
}  // some time the easy looking problem is not so easy it way hard then you think it way hard 