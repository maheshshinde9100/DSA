package recursion;

public class Fibonacci {
    public static void main(String[] args) {
        int n = 100;
        fibb(n);
        System.out.println("Using recursion :>");
        System.out.println(fibonacci(n));
    }
    //using looping statement --printing fibonacci series
    static void fibb(int n){
        int a=0,b=1;
        int c=0;
        while(c<n){
            c = a+b;
            a=b;
            b=c;
            System.out.println(c);
        }
    }
    
    static int fibonacci(int n){
        if(n<2){
            return n;
        }
        return fibonacci(n-1)+fibonacci(n-2);
    }
}