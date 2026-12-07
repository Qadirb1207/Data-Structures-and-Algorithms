package Graphs;

public class GraphUsingAdjacencyMatrix {
    private int vertices;
    int[][] graph;
    GraphUsingAdjacencyMatrix(int v){
        this.vertices = v;
        this.graph = new int[v][v];
    }

    public boolean addEdge(int src, int dest){
        boolean isAdded = false;
        if(src >= graph.length || dest >= graph[0].length){
            System.out.println("Invalid src or dest");
            return isAdded;
        }
        if(graph[src][dest] == 0){
            graph[src][dest] = 1;
            graph[dest][src] = 1;
            isAdded = true;
        }else{
            System.out.println("Path from "+src+" to "+dest+" already exists!!");
        }
        return isAdded;
    }

    public boolean removeEdge(int src, int dest){
        boolean isRemoved = false;
        if(src >= graph.length || dest >= graph[0].length){
            System.out.println("Invalid src or dest");
            return isRemoved;
        }
        if(graph[src][dest] == 1){
            graph[src][dest] = 0;
            graph[dest][src] = 0;
            isRemoved = true;
        }else{
            System.out.println("There is no path from "+src+" to "+dest);
        }
        return isRemoved;
    }

    public void display(){
        for(int i = 0; i < graph.length; ++i){
            for(int j = 0; j < graph[i].length; ++j){
                System.out.print(graph[i][j] +" ");
            }
            System.out.println();
        }
    }
}
