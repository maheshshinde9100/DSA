package graph;
import java.util.*;

public class PracticeGraph {
    public Map<Integer,List<Integer>>  adjList= new HashMap<>();
    PracticeGraph(List<Integer> list){
       for(Integer x: list){
           adjList.put(x,new ArrayList<>());
       }
    }
    void addEdge(int src,int dest,int weight){
        if(isPresent(src) && isPresent(dest)){
            adjList.get(src).add(dest);
            adjList.get(dest).add(src);
        }else{
            System.out.println("src or dest is invalid..!");
        }
    }
    boolean isPresent(int x){
        for(Integer key: adjList.keySet()){
            if(key == x) {
                return true;
            }
        }
        return false;
    }

    //BFS
    void BFS(int start){
        if(!isPresent(start)){
            System.err.println("\ninvalid starting vertex :> "+start);
            return;
        }

        Queue<Integer> q = new ArrayDeque<>();
        Set<Integer> visited  = new HashSet<>();
        q.offer(start);
        visited.add(start);
        System.out.println("\n\nGraph BFS Traversal starting from :> "+start+"\n");

        while(!q.isEmpty()){
            int current = q.poll();
            System.out.print(current+"\t");

            // List<Integer> list = adjList.get(current);

            for(int neighbour: adjList.getOrDefault(current, new ArrayList<>())){
                if(!visited.contains(neighbour)){
                    visited.add(neighbour);
                    q.offer(neighbour);
                }
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        /*
            1------2-------3
            |      |       |
            4------5-------6
        */
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6));
        PracticeGraph obj = new PracticeGraph(list);

        for(int i=0;i<list.size();i++){
            System.out.println("Enter (src,dest,weight) for "+list.size()+" egdes : ");
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int weight = sc.nextInt();
            obj.addEdge(src,dest,weight);
        }

    }
}
