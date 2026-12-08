package Graphs;

public class GraphDemo {
    public static void main(String[] args){
        GraphUsingAdjacencyMatrix myGraph = new GraphUsingAdjacencyMatrix(5);

        boolean isAdded1 = myGraph.addEdge(0, 1);
        if(isAdded1){
            System.out.println("Edge Added successfully!");
        }

        boolean isAdded2 = myGraph.addEdge(0, 2);
        if(isAdded2){
            System.out.println("Edge Added successfully!");
        }

        boolean isAdded3 = myGraph.addEdge(1, 3);
        if(isAdded3){
            System.out.println("Edge Added successfully!");
        }

        boolean isAdded4 = myGraph.addEdge(2, 3);
        if(isAdded4){
            System.out.println("Edge Added successfully!");
        }

        boolean isAdded5 = myGraph.addEdge(3, 4);
        if(isAdded5){
            System.out.println("Edge Added successfully!");
        }


        boolean isAdded6 = myGraph.addEdge(5, 6);


        

        myGraph.display();

        boolean isRemoved = myGraph.removeEdge(3, 4);
        if(isRemoved){
            System.out.println("Edge removed successfully!");
        }

        System.out.println();
        System.out.println("Graph After removing edge is: ");
        myGraph.display();




        GraphUsingAdjacencyList graph = new GraphUsingAdjacencyList(5);
        graph.addEdge(1, 4);
        graph.addEdge(4, 2);
        graph.addEdge(1, 3);

        graph.displayGraph();

        graph.removeEdge(4, 3);

        graph.displayGraph();
    }
}

