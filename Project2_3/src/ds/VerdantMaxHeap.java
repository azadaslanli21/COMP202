package ds;

/**
 * COMP202 – Assignment 2: Operation Verdant Archives
 * Part 2 – Toxicity Prediction Module (Max-Heap)
 *
 * Students: ONLY modify code inside the // TODO blocks.
 * Do NOT change the package name, class name, or method signatures.
 */
public class VerdantMaxHeap {

    /** Internal array storage for heap elements. */
    private int[] heap;
    /** Number of elements currently stored. */
    private int size;

    /** Default initial capacity (you may change this constant if desired). */
    private static final int DEFAULT_CAPACITY = 16;

    public VerdantMaxHeap() {
        this.heap = new int[DEFAULT_CAPACITY];
        this.size = 0;
    }

    // ----------------------------------------------------------------------
    // Public API
    // ----------------------------------------------------------------------

    /**
     * Inserts a new hazard score into the max-heap.
     */
    public void insert(int value) {
        // TODO: Insert value at the end of the array, resize if needed,
        // then call heapifyUp to restore the max-heap property.
    	
    	ensureCapacity();
    	heap[size] = value;
    	size++;
    	heapifyUp(size-1);
    }

    /**
     * @return the maximum hazard score without removing it.
     * Precondition: heap is not empty.
     */
    public int peekMax() {
        // TODO: Return the root element of the heap (maximum value).
    	
    	return heap[0];
    	
        //return 0; // placeholder so starter code compiles
    }

    /**
     * Removes and returns the maximum hazard score.
     * Precondition: heap is not empty.
     */
    public int extractMax() {
        // TODO: Remove and return the maximum element.
        // 1. Save heap[0].
        // 2. Move last element to index 0 and decrease size.
        // 3. Call heapifyDown(0) to restore heap property.
    	
    	int max = heap[0];
    	heap[0] = heap[size-1];
    	size--;
    	heapifyDown(0);
    	return max;
    	
        //int max = 0; // placeholder so starter code compiles
        //return max;
    }

    /**
     * @return true if heap is empty, false otherwise.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * @return current number of elements in the heap.
     */
    public int size() {
        return size;
    }

    // ----------------------------------------------------------------------
    // Private helpers (students will need to implement these).
    // ----------------------------------------------------------------------

    /** Restores heap property going upwards from index i. */
    private void heapifyUp(int i) {
        // TODO: Restore the max-heap property by swapping the element at index i
        // with its parent while it is greater than the parent. Parent index is (i - 1) / 2.
    	
    	int child = i;
    	int parent = (i-1)/2;
    	
    	while ((heap[child] > heap[parent]) && (child > 0)){
    		swap(child, parent);
    		child = parent;
    		parent = (child-1)/2;
    	}
    	
    }

    /** Restores heap property going downwards from index i. */
    private void heapifyDown(int i) {
        // TODO: Restore the max-heap property by comparing the element at index i
        // with its children and swapping with the larger child until the property holds.
    	
    	int parent = i;
    	
    	
    	while (parent*2+1 < size) {
    		int leftChild = parent*2+1;
    		int rightChild = parent*2+2;
    		int maxChild;
    		
    		if (rightChild < size && heap[rightChild] > heap[leftChild]) {
    			maxChild = rightChild;
    		}
    		else {
    			maxChild = leftChild;
    		}
    		
    		if (heap[parent] < heap[maxChild]) {
    			swap(parent, maxChild);
    			parent = maxChild;
    		}
    		else {
    			break;
    		}
    	}
    	
    }

    /** Doubles internal array capacity when full. */
    private void ensureCapacity() {
        // TODO: When the internal array is full, create a new array with double capacity,
        // copy existing elements, and update the heap reference.
    	if (size == heap.length) {
    		int newSize = size*2;
    		int[] newHeap = new int[newSize];
    		
    		for (int i=0; i<size; i++) {
    			newHeap[i] = heap[i];
    		}
    		
    		heap = newHeap;
    	}
    }

    /** Swaps two entries in the heap array. */
    private void swap(int i, int j) {
        // TODO: Swap heap[i] and heap[j].
    	int temp = heap[i];
    	heap[i] = heap[j];
    	heap[j] = temp;
    }
}

