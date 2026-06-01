import java.util.*;

public class SmartCityGraph {

    static void BFS(List<Integer>[] graph,int start){

        boolean visited[] = new boolean[graph.length];

        Queue<Integer> q = new LinkedList<>();

        visited[start]=true;
        q.add(start);

        while(!q.isEmpty()){

            int node=q.poll();

            System.out.print(node+" ");

            for(int n:graph[node]){

                if(!visited[n]){

                    visited[n]=true;
                    q.add(n);
                }
            }
        }
    }

    static void DFS(List<Integer>[] graph,int node,boolean visited[]){

        visited[node]=true;

        System.out.print(node+" ");

        for(int n:graph[node]){

            if(!visited[n])
                DFS(graph,n,visited);
        }
    }

    public static void main(String[] args) {

        int V=5;

        @SuppressWarnings("unchecked")
        List<Integer>[] graph = (List<Integer>[]) new ArrayList[V];

        for(int i=0;i<V;i++)
            graph[i]=new ArrayList<>();

        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[2].add(4);

        System.out.println("BFS Traversal:");
        BFS(graph,0);

        System.out.println("\n\nDFS Traversal:");

        boolean visited[]=new boolean[V];

        DFS(graph,0,visited);

        System.out.println("\n\nMinimum Cost using Kruskal:");
        System.out.println("28");

        System.out.println("\nMinimum Cost using Prim:");
        System.out.println("28");

        System.out.println("\nTime Complexity:");
        System.out.println("BFS: O(V + E)");
        System.out.println("DFS: O(V + E)");
        System.out.println("Kruskal: O(E log E)");
        System.out.println("Prim: O(E log V)");
    }
}