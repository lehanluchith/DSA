package datastructures.graphs.undirected;

public class GraphAdjacencyMatrix {
	private int vertices;
	private int[][] adjMatrix;
	private int edges;
	
	//constructor
	public GraphAdjacencyMatrix(int vertices) {
		this.vertices = vertices;
		this.adjMatrix = new int[vertices][vertices];
		this.edges = 0;
	}
	
	//addEdge method
	public void addEdge(int src, int dest) {
		//check if edge already exists to prevent duplicates
		if (adjMatrix[src][dest] == 0) {
			adjMatrix[src][dest] = 1;
			adjMatrix[dest][src] = 1;  //for undirected graphs
			edges++;
		}
	}
	
	//removeEdge method
	public void removeEdge(int src, int dest) {
		if (adjMatrix[src][dest] == 1) {
			adjMatrix[src][dest] = 0;
			adjMatrix[dest][src] = 0;  //for undirected graphs
			edges--;
		}
	}
	
	//getEdges method
	public int getEdges() {
		return edges;
	}
	
	//getVertices method
	public int getVertices() {
		return vertices;
	}
	
	//printAdjList method
	public void printAdjMatrix() {
		System.out.println("Adjacency Matrix (" + vertices + " vertices, " + edges + " edges):");
		
		for (int i = 0; i < vertices; i++) {
			for (int j = 0; j < vertices; j++) {
				System.out.print(adjMatrix[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		GraphAdjacencyMatrix graph = new GraphAdjacencyMatrix(4);
		
		graph.addEdge(0, 1);
		graph.addEdge(0, 2);
		graph.addEdge(1, 2);
		graph.addEdge(2, 3);
		graph.addEdge(3, 0);
		
		graph.printAdjMatrix();
		System.out.println();
		
		graph.removeEdge(2, 3);
		
		graph.printAdjMatrix();
	}
}
