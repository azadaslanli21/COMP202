package ds;

/**
 * Dijkstra's shortest path algorithm.
 */
public class Dijkstra {

    /**
     * Runs Dijkstra from source s.
     * Returns array dist[] such that dist[v] = shortest distance s -> v.
     */
    public int[] shortestPath(Graph g, int s, char[] output) {

        int n = g.size();
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        int x = 0; // output index
        char[] S = output;

        // TODO: Apply the dijkstra algorithm 
        
        for (int i=0; i<n; i++) {
        	dist[i] = Integer.MAX_VALUE;
        	visited[i] = false;
        }
        
        dist[s] = 0;
        
        Heap d_heap = new Heap();
        d_heap.insert(0, s);
        
        while (! d_heap.isEmpty()) {
        	Heap.Entry ent = d_heap.remove();
        	int e = (int) ent.value;
        	
        	if (visited[e]) {
        		continue;
        	}
        	
        	if (x < output.length) {
                S[x] = g.labelOf(e);
                x++;
            }
        			
        	Graph.Node curr = g.getAdj(e);
        	while (curr != null) {
        		Graph.Edge edg = curr.edge;
        		int v = edg.to;
        		int w = edg.weight;
        		
        		if ((!visited[v] && dist[e] != Integer.MAX_VALUE) && (dist[e] + w < dist[v])) {
                    dist[v] = dist[e] + w;
                    d_heap.insert(dist[v], v);
                }
        		
        		curr = curr.next;
        	}
        	
        	visited[e] = true;
        	
        }
        
        
        //////////////////////////////////////////////////////////////////////////////////////////////////////////////
        return dist;
    }
}
