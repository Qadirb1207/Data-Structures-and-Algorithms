package Trees.Heaps.Problems;

public class HeapImplementation {
    private int[] heap;
    private int size;
    private static final int DEFAULT = 5;
    
    HeapImplementation(){
        this(DEFAULT);
    }

    HeapImplementation(int size){
        this.heap = new int[size];
        this.size = 0;
    }

    public void insert(int val){
        if(size == heap.length){
            System.out.println("Heap is full!!");
            return;
        }
        heap[size] = val;
        int curr = size;
        size++;

        
        while(curr >= 0 && heap[curr] > heap[(curr-1)/2]){
            int parent = (curr-1)/2;
            int temp = heap[parent];
            heap[parent] = heap[curr];
            heap[curr] = temp;

            curr = parent;
        }
    }

    public int extractMax(){
        if(size == 0){
            System.out.println("There is nothing in the heap");
            return -1;
        }
        //first replace the maximum element with the last one
        int max = heap[0];
        heap[0] = heap[size-1];
        --size; //reducing the size!!!!!!!!!!!
        //start from the first element
        int curr = 0;
        while(true){
            //find its left and right children
            int left = 2*curr +1;
            int right = 2*curr+2;
            int largest = curr;
            //if the left child exists (left < size) AND left child is greater 
            //than the starting element make the left index the largest 
            if(left < size && heap[left] > heap[largest]) largest = left;
            
            //if the right child exists (right < size) AND right child is greater 
            //than the current largest (either the left or the current child) make the right
            //child the largest one
            if(right < size && heap[right] > heap[largest]) largest = right;

            //if there exists a largest element beneath the current child (largest != curr) swap both
            if(largest != curr){
                int temp = heap[curr];
                heap[curr] = heap[largest];
                heap[largest] = temp;

                //take the curr one step/level down
                curr = largest;
            }else{
                break;
            }
        }



        return max;
    }


    public void display(){
        for(int i: heap){
            System.out.print(i+" ");
        }
        System.out.println();
    }
}
