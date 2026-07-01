import java.util.*;

public class BFSOfGraph {

    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            src = s; 
            dest = d;
        }
    }

    public static void addGraph(ArrayList<Edge>[] graph, int v) {

        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));

        graph[6].add(new Edge(6, 5));
    }

    
    public static void printGraphEdges(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            System.out.print(i + " -> ");

            for (int j = 0; j < graph[i].size(); j++) {
                System.out.print(graph[i].get(j).dest + " ");
            }

            System.out.println();
        }
    }

      
    public static void bfs(ArrayList<Edge>[] graph, int start) {

        boolean[] visited = new boolean[graph.length];
        Queue<Integer> q = new LinkedList<>();

        q.add(start);

        while (!q.isEmpty()) {

            int curr = q.remove();

            if (!visited[curr]) {
                visited[curr] = true;
                System.out.print(curr + " ");

                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);

                    if (!visited[e.dest]) {
                        q.add(e.dest);
                    }
                }
            }
        }
    }

    

    public static void main(String[] args) {

        int N = 7;
        ArrayList<Edge>[] graph = new ArrayList[N];

        addGraph(graph, N);

        System.out.println("Graph:");
        printGraphEdges(graph);

        System.out.print("\nBFS Traversal: ");
        bfs(graph, 0);
    }
}