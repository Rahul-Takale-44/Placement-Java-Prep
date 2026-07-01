
import java.util.ArrayList;


public class Graph {


    public static  void main(String[] args) {
        int v = 5;

        ArrayList<Edge> graph[] = new ArrayList[v];

        for(int i = 0; i < v; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        graph[1].add(new Edge(1, 3));
        
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));   
        graph[3].add(new Edge(3, 4 ));

        graph[4].add(new Edge(4, 3));

    
            for(int j = 0; j < graph[1].size(); j++){
                Edge e = graph[1].get(j);
                System.out.println(e.src + "->" + e.dest);
            }
        

    }
}

class Edge {
    int src;
    int dest;

    Edge(int s, int d) {
        this.src = s;
        this.dest = d;
    }
}
   