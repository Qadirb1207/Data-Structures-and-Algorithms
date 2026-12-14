package Trees.Heaps.Problems;

public class HeapDemo {
    public static void main(String[] args){
        HeapImplementation heap = new HeapImplementation();

        heap.insert(1);
        heap.insert(3);
        heap.insert(31);
        heap.insert(34);
        heap.insert(10);
        heap.insert(13);

        

        heap.display();
        System.out.println("The largest element in the HEAP is: "+heap.extractMax());
        System.out.println("The largest element in the HEAP is: "+heap.extractMax());
        System.out.println("The largest element in the HEAP is: "+heap.extractMax());
        System.out.println("The largest element in the HEAP is: "+heap.extractMax());
        System.out.println("The largest element in the HEAP is: "+heap.extractMax());
        System.out.println("The largest element in the HEAP is: "+heap.extractMax());
    }
}

