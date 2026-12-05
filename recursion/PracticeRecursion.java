package recursion;

import java.util.HashMap;
import java.util.Map;

public class PracticeRecursion {
    static int count = 0;
    static int sum  =0;
    static Map<Integer,Integer> memo = new HashMap<>();
    public static void main(String[] args) {
        int n = 5; // 1 2 3 4 5
                   // 5 4 3 2 1
        // System.out.println(printOneToN(n)); //done
        // System.out.println(printNToOne(n)); //done
        // System.out.println(printBoth(n)); //done

    //     int x = 2, y = 5;      // Power of a number (a^b)
    //    System.out.println(pow(x, y));  // Input: 2^5 → Output: 32


    // System.out.println(tribonacci(10));

        // System.out.println(NtoOne(5));
        System.out.println("Printing Prime Numbers using Recursion :>");
        printPrimes(0,10);
    }

    private static int printOneToN(int n) {
        if(n==1){
            return 1;
        }
        int val = printOneToN(n-1);
        System.out.println(val);
        return n;
    }

    private static int printNToOne(int n) {
        if (n <= 1) {
            return n;
        }
        System.out.print(n + " ");
        return printNToOne(n - 1);
    }

    private static int printBoth(int n) {
      if(n==1){
        return 1;
      }
      System.out.println(n);
      int val = printBoth(n-1);
      System.out.println(val);
      return n;
    }

    private static int pow(int x, int n) { //x^y
        if (n == 0) {
            return 1;
        } else if (n > 0) {
            return x * pow(x, n - 1);
        } else {
            return 1 / pow(x, -n);
        }
    }

    private static int tribonacci(int n){
        if(n==0) return 0;
        if(n==1) return 1;
        if(n==2) return 1;

        if(memo.containsKey(n)){
            return memo.get(n);
        }
        sum =  tribonacci(n-1) + tribonacci(n-2) + tribonacci(n-3);
        memo.put(n,sum);
        return sum;
    }
    
    //practice
    private static int NtoOne(int n){
        if(n==1){
            return 1;
        }
        System.out.println(n);
        return NtoOne(n-1);
    }

    private static boolean isPrime(int n,int i){
        if(n<2){
            return false;
        }
        if(i*i > n){
            return true;
        }
        if(n%i==0){
            return false;
        }
        return isPrime(n, i+1);
    }

    static void printPrimes(int current,int n){
        if(current > n)
            return;

        if(isPrime(current,2))
            System.out.println(current+" ");
        printPrimes(current+1, n);
    }
    // GCD using Euclidean Algorithm recursively
    static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    // Check if array is sorted recursively
    static boolean isSorted(int[] arr, int index) {
        if (index >= arr.length - 1) {
            return true;
        }
        return arr[index] <= arr[index + 1] && isSorted(arr, index + 1);
    }

    // Linear Search recursively
    static int linearSearch(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return linearSearch(arr, target, index + 1);
    }

    // Sum of digits recursively
    static int sumOfDigits(int n) {
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumOfDigits(n / 10);
    }

    // Count zeros recursively
    static int countZeros(int n, int count) {
        if (n == 0) {
            return count;
        }
        if (n % 10 == 0) {
            return countZeros(n / 10, count + 1);
        }
        return countZeros(n / 10, count);
    }
    
}
