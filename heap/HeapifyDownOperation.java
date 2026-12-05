package heap;
import java.util.*;
import java.lang.*;
import java.io.*;

class HeapifyDownOperation
{
    static void heapifyDown(List<Integer> heap,int index){
        int smallest = index;
        int left = 2*index  +1;
        int right = 2*index +2;
        int n= heap.size();
        
        if(left < n && heap.get(left)<heap.get(smallest))
        smallest = left;
        if(right < n && heap.get(right) < heap.get(smallest))
        smallest = right;
        
        if(smallest!=index){
            Collections.swap(heap,index,smallest);
            heapifyDown(heap,smallest);
        }
    }
    static void printHeap(Queue<Integer> q){
        for(Integer x: q){
            System.out.print(x+" ");
        }
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

// 		Queue<Integer> q = new PriorityQueue<>(); //min heap
// 		for(int i=0;i<n;i++){
// 		    int temp = sc.nextInt();
// 		    q.add(temp);
// 		}
		
// 		q.remove();
// 		for(int i=0;i<n-1;i++){
// 	        printHeap(q);
// 	       	System.out.println();
// 	    	q.remove();
// 		}

		List<Integer> heap = new ArrayList<>();
		for(int i=0;i<n;i++){
		    heap.add(sc.nextInt());
		}
		
		while(heap.size() > 0){
		    heap.set(0,heap.get(heap.size()-1));
		    heap.remove(heap.size()-1);
		    
		    if(heap.size()>0){
		        heapifyDown(heap,0);
		        for(int val: heap){
		            System.out.print(val+" ");
		        }
		        System.out.println();

		    }
		}
	}
}
