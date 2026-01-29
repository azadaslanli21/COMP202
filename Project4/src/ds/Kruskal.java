package ds;

/**
 * Kruskal’s Minimum Spanning Tree Algorithm
 * Computes a minimum spanning tree of graphg using Kruskal's algorithm.
 */
public class Kruskal {

    public void computeMST(Graph g) {

        // TODO: Initialize the data structures required by Kruskal’s algorithm
    	int n = g.size();
    	UnionFind uf = new UnionFind(n);
    	Graph.Edge[] edgs = g.edges();
    	Heap k_heap = new Heap();
    	
        // TODO: Implement Kruskal's algorithm
    	for (int i=0; i<edgs.length; i++) {
    		if (edgs[i] != null) {
    			k_heap.insert(edgs[i].weight, edgs[i]);
    		}
    	}
    	
        // TODO: Print the MST
    	int mst_edgs = 0;
    	
    	System.out.println("Minimum Spanning Tree:");

        while (!k_heap.isEmpty() && mst_edgs<n-1) {
            Heap.Entry entry = k_heap.remove();
            Graph.Edge e = (Graph.Edge) entry.value;

            if (uf.find(e.from) != uf.find(e.to)) {
                uf.union(e.from, e.to);
                mst_edgs++;

                System.out.println(g.labelOf(e.from) + " - " + g.labelOf(e.to) + " (" + e.weight + ")");
            }
        }
    	
    }
}
