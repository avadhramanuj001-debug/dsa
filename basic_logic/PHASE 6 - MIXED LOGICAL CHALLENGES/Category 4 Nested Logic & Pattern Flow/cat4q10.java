//Print numbers in a spiral-like pattern (conceptual dry run).

import java.util.Scanner;

public class cat4q10 {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int count = 1;
        int row = 0;
        int column = 0;

        int[][] grid = new int[n1][n1];

        while (count <= n1 * n1) {
            //left to right 
            while (column + 1 >= 0 && column + 1 < n1 && grid[row][column + 1] == 0) {
                grid[row][column] = count;
                column++;
                count++;
            }
          
            //right to down
            while (row + 1 >= 0 && row + 1 < n1 && grid[row+1][column] == 0) { 
                grid[row][column] = count;
                row++;
                count++;
            }

            //down-right to down-left 
            while(column - 1 >= 0 && column - 1 < n1 && grid[row][column - 1] == 0){
                grid[row][column] = count;
                column--;
                count++;
            }
            
            //down to up 
             while (row - 1 >= 0 && row - 1 < n1 && grid[row-1][column] == 0) { 
                grid[row][column] = count;
                row--;
                count++;
            }
           
           if(count == n1*n1){
              grid[row][column] = count;
              break;
           }
        }

        for (int idx = 0; idx < grid.length; idx++) {
             for(int i =0; i<grid[idx].length; i++){
                System.out.printf("%4d", grid[idx][i]);
             }
            System.out.println();
        }

    }
}

/*
explanation 
first we take n meaning the gride  form the user then get the count =1 and row and column = 0 and new 2d array of the size n and then we run the while loop till count become <= n * n 
then left to right in all the inner loop we see is next book should empty and exit in gride length not outside  and while that is true we put the count in that 2d array and make the count++ 

for let - right we check column + 1 should exit and empty and if it is the put count and make count++ and also the column++ as well 
for right - down we check row + 1 should exit and empty and if it is the put count and make count++ and also the row++ as well 
for down(right) - down(left) we check column - 1 should exit and empty and if it is the put count and make count++ and also the column-- as well 
for down to up  we check row - 1 should exit and empty and if it is the put count and make count++ and also the row-- as well

then it will miss the last spot so that why we make one more if (count == n * n) then it will take the count add in that last gride and break the loop 

then after the while loop we need to print 
and for print we use two loop first one is for row and second is for column first print all the column first then make one line break and start form second row  

*/