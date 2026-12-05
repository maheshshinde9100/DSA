package practice;

import java.util.Scanner;

public class GraphPractice {
    class Graph {
        int data;
        int weight;
        Graph next;

        Graph(int data, int weight) {
            this.data = data;
            this.weight = weight;
            next = null;
        }
    }

    int[] arr = new int[100];
    int v;
    Graph[] graph = new Graph[100];

    GraphPractice(int v, int[] vertices) {
        this.v = v;
        for (int i = 0; i < v; i++) {
            arr[i] = vertices[i];
        }
    }

    public void addEdge(int src, int dest, int weight) {
        int srcIndex = getIndex(src);
        int destIndex = getIndex(dest);
        if (srcIndex != -1 && destIndex != -1) {
            Graph newNode = new Graph(dest, weight);
            newNode.next = graph[srcIndex];
            graph[srcIndex] = newNode;

            newNode = new Graph(src, weight);
            newNode.next = graph[destIndex];
            graph[destIndex] = newNode;
        }
    }

    public int getIndex(int vertex) {
        for (int i = 0; i < v; i++) {
            if (arr[i] == vertex) {
                return i;
            }
        }
        return -1;
    }

public void display(){
    for(int i=0;i<v;i++){

        System.out.print("\n"+arr[i]+" -> ");
        
        Graph temp = graph[i];
        while(temp!=null){
            System.out.print("("+temp.data+","+temp.weight+") ->\t");
            temp = temp.next;
        }
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of Vertices : ");
        int v = sc.nextInt();
        int[] arr  = new int[v];
        System.out.println("Enter all the Vertices : ");
        int i = 0;
        while(i<v){
            arr[i] = sc.nextInt();
            i++;
            if(i==v){
                break;
            }
        }
        GraphPractice obj = new GraphPractice(v, arr);
        i = 0;
        while(i<v){
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int weight = sc.nextInt();
            obj.addEdge(src, dest, weight);
            i++;
        }

        obj.display();
    }
}