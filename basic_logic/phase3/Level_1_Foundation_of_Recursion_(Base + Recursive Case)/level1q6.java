//Print factorial of a number recursively
public class level1q6{
  public static void main(String args[]){
   System.out.println(recursiveproduct(5));
}
  public static int  recursiveproduct(int n){
       
    if(n <= 1) {return n; }
       return n * recursiveproduct(n-1);
  }

}
/*
explanation 
first in main method we call this function and print it 
then we call recursiveproduct function in that we take n as input
if (n == 1) we will stop this the base condition 
and if not then we do this return n * call the function again and pass this n-1 we do this till we get to the base and then in this we are passing n-1 so it changing it so n == 1 is possible and we it does we return  the n to main method and there we print it the final result  

  */