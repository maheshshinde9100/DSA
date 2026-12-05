package recursion;
public class Factorial {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(factorial(n, 1));
        //factorials : 1,2,6,24,120...
        System.out.println("factorial Using Loop :>");
        System.out.println(factorialUsingLoop(n,5));
    }
    //using looping statemnt
    static int factorialUsingLoop(int n,int fact){
        for(int i=1;i<n;i++){
            fact *= i;
        }
        return fact;
    }
    //using recursion
    static int factorial(int n,int fact){
        if(n==1) {
            return fact;
        }
        return factorial(n-1, fact*n);
    }
}
