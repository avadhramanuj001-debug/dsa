//Find nth Fibonacci number recursively

public class level1q8 {

    public static void main(String args[]) {
        System.out.println(fibonacci(6));
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n-1) + fibonacci(n - 2);
    }
}

/*
explanation 
first in main method we call fibonacci  
in that function we do is this first in base case is stopping at 1 or 0 less then this 
if it stop then we return that number 
then in return we do is fibonacci(n-1) pervious pos and + fibonacci(n - 2) this pervious to pervious pos and add them to make new one and return it do this 

like this 
fib(3)
├── fib(2)
│   ├── fib(1)  → base case, gives 1
│   └── fib(0)  → base case, gives 0
└── fib(1)      → base case, gives 1

fib(4) -> fib(3) + fib(2) => 2 + 1 => 3
fib(3) -> fib(2) + fib(1) => 1 , so fib(2) + 1;, here it become 1 +1 = > 2
fib(2) -> fib(1) + fib(0) = > 0 + 1 => because of the base case 0 + 1 = 1


3 pos 
0 <- pos 1 = n1 
1 <- pos 2 = n2
1 <- pos 3 = n3 


*/