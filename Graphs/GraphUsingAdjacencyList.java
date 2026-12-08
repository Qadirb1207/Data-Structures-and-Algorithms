package Graphs;

public class GraphUsingAdjacencyList {
    private int vertices;
    private Node[] list;

    GraphUsingAdjacencyList(int vertices){
        if(vertices > 0){
            this.vertices = vertices;
            this.list = new Node[vertices];
        }else{
            System.out.println("Invalid number of vertices");
        }
    }

    public void addEdge(int src, int dest){
        if(src >= list.length){
            System.out.println("Invalid source! Source should be between 0 and "+(list.length-1));
            return;
        }

        if(dest >= list.length){
            System.out.println("Invalid Destination! Destination should be between 0 and "+(list.length-1));
            return;
        }
        Node newNode = new Node(dest);
                
        //adding path from src to dest
        if(list[src] == null){
            list[src] = newNode;         
        }else{
            newNode.next = list[src];
            list[src] = newNode;
        }

        newNode = new Node(src);
        //adding path from dest to src (FOR UNDIRECTED GRAPH)
        if(list[dest] == null){
            list[dest] = newNode;
        }else{
            newNode.next = list[dest];
            list[dest] = newNode;
        }

        System.out.println("Edge Added Successfully!");
    }


    public void removeEdge(int src, int dest){
        if(src >= list.length){
            System.out.println("Invalid source! Source should be between 0 and "+(list.length-1));
            return;
        }

        if(dest >= list.length){
            System.out.println("Invalid Destination! Destination should be between 0 and "+(list.length-1));
            return;
        }

        // removing path from src to dest
        if(list[src] != null && list[src].data == dest){
            list[src] = list[src].next;
            if(list[dest] != null && list[dest].data == src)
                list[dest] = list[dest].next;
        }else{
            System.out.println("No path exists from "+src+" to "+dest);
        }


    }

    public void displayGraph(){
        for(int i = 0; i < list.length; ++i){
            Node node = list[i];


            while(node != null){
                System.out.print(i +" -> "+ node.data+" ");
                node = node.next;
            }
            System.out.println();
        }
    }
    private class Node{
        private int data;
        private Node next;

        public Node(int data){
            this.data  = data;
            this.next = null;
        }
    }



}
