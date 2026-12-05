public class Basic {
    static String swap(int a, int b){
    a = a^b;
    b = a^b;
    a = a^b;
    return "A="+a+", B="+b;
   //swap without using extra variable
    }
    
    // finding is prime or not
    static boolean isPrime(int x){
        for(int i=2;i<Math.sqrt(x);i++){
            if(x%i == 0){
                return false;
            }
        }
        return true;
    }
    
    //simple fibonacci series logic
    static void fibonacci(int x){
        int a = 0;
        int b = 1;
        int c = 0;
        while(c<=x){
            System.out.print(c+"\t");
            c = a+b;
            a = b;
            b = c;
        }
    }
    static int fib(int n){
        if(n<2) return n;
        return fib(n-1)+fib(n-2);
    }
    static int fibMemo(int n,int[] dp){
        if(n<2){
            dp[n] = n;
            return dp[n];
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        dp[n] = fibMemo(n-1, dp) + fibMemo(n-2, dp);
        return dp[n];
    }
    
    public static void main(String[] args) {
        System.out.println(swap(1,2));
        System.out.println(isPrime(11));
        fibonacci(100);
        System.out.println(fib(5));

        System.out.println(fibMemo(5, new int[5]));


    }
}