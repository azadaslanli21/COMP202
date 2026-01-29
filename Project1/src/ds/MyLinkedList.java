package ds;

public class MyLinkedList {
    /**
     * Simplified linked list for the cryptanalysis storyline. 
     * Implement basic operations: add, get, size, and optimized duplicate detection.
     */
    private Node head;
    private int size = 0;

    public MyLinkedList() {
        this.head = null;
    }

    /** Adds a new node with the specified data at the end of the list. */
    public void add(String data) {
        // TODO: Append new node to the tail of the list and increment size
    	Node newNode = new Node(data);
    	
    	if (this.size == 0) {
    		this.head = newNode;
    	}
    	else {
    		Node currentNode = this.head;
    		
    		while (currentNode.getNext() != null) {
    			currentNode = currentNode.getNext();
    		}
    		
    		currentNode.setNext(newNode);
    	}
    	
    	size++;
    }

    /** Returns the data of the node at the specified index. */
    public String get(int index) {
        // TODO: Validate index, traverse and return data at index
    	
    	/* Validation Part*/
    	if (index < 0 || index >= this.size) {
    		throw new IndexOutOfBoundsException("Index: " + index + "out of bounds. Actual size: " + this.size);
    	}
    	
    	
    	/*Search Part*/   	
    	Node currentNode = this.head;
    	
    	for (int i = 0; i < index; i++) {
    		currentNode = currentNode.getNext();
    	}
    	
        return currentNode.getData();
    }

    /** Returns the number of elements in the list. */
    public int size() {
        // TODO: return size
        return this.size;
    }

    /*
     * Brute-force quad duplicate detection.
     * - Iterate i from 0..size-1, j from i+1..size-1
     * - Extract first 4 chars of data (quad) and compare
     * - Return formatted success string when found; otherwise not found
     */
    public String findDuplicateQuadsBruteForce() {
        // TODO: Implement nested loops to search for duplicate quads
    	Node iNode = this.head;
    	for (int i = 0; i < this.size-1; i++) {
    		String quad1 = iNode.getData().substring(0,4);
    		
    		Node jNode = iNode.getNext();
    		for (int j = i+1; j < this.size; j++) {
    			String quad2 = jNode.getData().substring(0,4);
    			
    			if (quad1.equals(quad2)) {
    				return String.format("Duplicate found: %s", quad1);
    						
    			}
    			
    			
    			jNode = jNode.getNext();
    		}
    		
    		iNode = iNode.getNext();
    	}
    	
        return "No duplicates found.";
    }

    /*
     * Optimized duplicate quad detection using MyBag.
     * - Create MyBag and scan once
     * - On each element, compute quad and check bag.contains(quad)
     * - If seen, return success; else add to bag
     *
     * Reminder: MyBag is just another singly linked list. contains(...) will be
     * a linear scan, so both duplicate-detection methods have an O(n^2) worst case 
     * for the updated version; the improvement is in practical early exits.
     * No hashing or additional libraries are expected for this homework.
     */
    public String findDuplicateQuadsOptimized() {
        // TODO: Use MyBag to track seen quads; return as soon as duplicate found
    	MyBag seenQuadBag = new MyBag();
    	Node currentNode = this.head;
    	
    	while (currentNode != null) {
    		String quad = currentNode.getData().substring(0, 4);
    		
    		if (seenQuadBag.contains(quad)) {
    			return String.format("Duplicate found: %s", quad);
    		}
    		
    		seenQuadBag.add(quad);
    		currentNode = currentNode.getNext();
    	}
        return "No duplicates found.";
    }

    /*
     * COMPLEXITY ANALYSIS SECTION
     * 
     * After implementing both methods, run the benchmarks and fill in your analysis:
     * 
     * findDuplicateQuadsBruteForce Complexity: ___
     * findDuplicateQuadsOptimized Complexity: ___
     * 
     * Explanation: ___
     * 
     * Report your timing results from the benchmarks here:
     * N=32: brute(earlyDup)=___ms, brute(noDup)=___ms, opt(earlyDup)=___ms, opt(noDup)=___ms
     * N=1024: brute(earlyDup)=___ms, brute(noDup)=___ms, opt(earlyDup)=___ms, opt(noDup)=___ms
     * N=4096: brute(earlyDup)=___ms, brute(noDup)=___ms, opt(earlyDup)=___ms, opt(noDup)=___ms
     * N=16384: brute(earlyDup)=___ms, brute(noDup)=___ms, opt(earlyDup)=___ms, opt(noDup)=___ms
     * (If any single run would exceed 5 minutes, stop it and record "5 minutes (capped)" 
     * there will be no point deduction in such a case if you have the implementation.)
     * 
     */
}
