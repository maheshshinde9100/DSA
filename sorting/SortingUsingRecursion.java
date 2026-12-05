public class SortingUsingRecursion {
    public static void main(String[] args) {
        int[] arr = {100,70,2,80,40,90};
        System.out.println("Before Sort : ");
        printArray(arr);
        System.out.println("\n\nAfter Sort : ");
//        bubbleSort(arr,arr.length);
//        printArray(arr);

//        selectionSort(arr,arr.length);
//        printArray(arr);

        insertionSort(arr,arr.length);
        printArray(arr);
    }
    static void bubbleSort(int[] arr,int n){
        if(n==1) return;
        int count = 0;
        for(int i=0;i<n-1;i++) {
            if (arr[i] > arr[i + 1]) {
                swap(arr, i, i + 1);
                count++;
            }
        }
            if(count==0) return;
            bubbleSort(arr,n-1);
    }
    static void selectionSort(int[] arr,int n){
        //using loops
        for(int i=0;i<n;i++){
            int minIndex = i;
            for(int j=i+1;j<n;j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
    static void insertionSort(int[] arr,int n){
        for(int i=1;i<arr.length;i++){
            int key = arr[i];
            int j = i-1;
            while (j>=0 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }
    static void swap(int[] arr,int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    static void printArray(int[] arr){
        for(Integer x: arr){
            System.out.print(x+", ");
        }
    }
}
