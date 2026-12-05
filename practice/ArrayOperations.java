package practice;

import java.util.Arrays;

public class ArrayOperations {
    public static void main(String[] args) {
        int[] arr = new int[] { 1, 2, 3, 4, 5 };
        int k = 2;
        System.out.println("Before Array Rotation :> ");
        printArray(arr);
        System.out.println("After Array Rotation :> ");
        rotateArray(arr,k);
    }

    static void rotateArray(int[] arr,int k) {
        int[] left = reverse(arr,0,k);
        int[] right = reverse(arr,k,arr.length-1);
        int[] combined = new int[arr.length-1];
        for(int i=0;i<left.length-1;i++){
            combined[i] = left[i];
        }
        for(int i=k;i<right.length-1;i++){
            combined[i] = right[i];
        }
        int[] rotatedArr = reverse(combined, 0, combined.length-1);
        printArray(rotatedArr);
    }
    static int[] reverse(int[] arr,int start,int end){
        while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }

    static void printArray(int[] arr) {
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

}
