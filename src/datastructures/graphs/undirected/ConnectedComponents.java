package datastructures.graphs.undirected;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ConnectedComponents {
	private int vertices;
	private List<List<Integer>> adjList;
	private int edges;
	
	//constructor
	public ConnectedComponents(int vertices) {
		this.vertices = vertices;
		this.adjList = new ArrayList<>(vertices);
		this.edges = 0;
		
		for (int i = 0; i < vertices; i++) {
			adjList.add(new ArrayList<>());
		}
	}
	
	//addEdge method
	public void addEdge(int src, int dest) {
		if (!adjList.get(src).contains(dest)) {
			adjList.get(src).add(dest);
			adjList.get(dest).add(src);  //for undirected graphs
			edges++;
		}
	}
	
	//removeEdge method
	public void removeEdge(int src, int dest) {
		if (adjList.get(src).contains(dest)) {
			adjList.get(src).remove(Integer.valueOf(dest));
			adjList.get(dest).remove(Integer.valueOf(src));  //for undirected graphs
			edges--;
		}
	}
	
	//getVertices method
	public int getVertices() {
		return vertices;
	}
	
	//getEdges method
	public int getEdges() {
		return edges;
	}
	
	//printAdjList method
	public void printAdjList() {
		System.out.println("Adjacency List (" + vertices + " vertices, " + edges + " edges):");
		
		for (int i = 0; i < vertices; i++) {
			System.out.print("Vertex " + i + ": -> ");
			
			for (int vertex : adjList.get(i)) {
				System.out.print(vertex + " -> ");
			}
			System.out.println("null");
		}
	}
	
	//isConnected method - checks if a edge exists between two vertices
	public boolean isConnected(int src, int dest) {
		if (src == dest) return true;  //edge case
		
		boolean[] visitedArr = new boolean[vertices];
		Queue<Integer> queue = new LinkedList<>();
		
		//mark starting vertex as visited and add to queue
		visitedArr[src] = true;
		queue.add(src);
		
		//perform BFS level by level
		while (!queue.isEmpty()) {
			int current = queue.poll();
			
			for (int vertex : adjList.get(current)) {
				//if target destination is reached
				if (vertex == dest) {
					return true;
				}
				
				//mark adjacency vertices and add to queue
				if (!visitedArr[vertex]) {
					visitedArr[vertex] = true;
					queue.add(vertex);
				}
			}
		}
		return false; //queue emptied without reaching destination
	}
	
	//isGraphFullyConnected method - checks if all vertices in the graph are connected
	public boolean isGraphFullyConnected() {
		if (vertices == 0) return true;
		
		boolean[] visitedArr = new boolean[vertices];
		Queue<Integer> queue = new LinkedList<>();
		
		visitedArr[0] = true;
		queue.add(0);
		int visited = 1;  //count of reachable vertices
		
		//run BFS from vertex 0 to visit all connected vertices
		while (!queue.isEmpty()) {
			int current = queue.poll();
			
			for (int vertex : adjList.get(current)) {
				if (!visitedArr[vertex]) {
					visitedArr[vertex] = true;
					queue.add(vertex);
					visited++;  //increment count every time a new vertex is reached
				}
			}
		}
		return visited == vertices;  //if true, the entire graph is connected
	}
	
	//countConnectedComponents method
	public int countConnectedComponents() {
		boolean[] visitedArr = new boolean[vertices];
		int components = 0;
		
		for (int i = 0; i < vertices; i++) {
			if (!visitedArr[i]) {
				components++;
				dfsComponentHelper(i, visitedArr, null);  //visit all nodes in this component
			}
		}
		return components;
	}
	
	//DFS helper method to mark and  collect all reachable vertices in a component
	private void dfsComponentHelper(int current, boolean[] visitedArr, List<Integer> compList) {
		visitedArr[current] = true;
		
		//add to component list if provided
		if (compList != null) {
			compList.add(current);
		}
		
		List<Integer> adjVertices = adjList.get(current);
		
		//reverse loop to keep stack order consistent across DFS implementations
		for (int i = adjVertices.size() - 1; i >= 0; i--) {
			int vertex = adjVertices.get(i);
			
			if (!visitedArr[vertex]) {
				dfsComponentHelper(vertex, visitedArr, compList);
			}
		}
	}
	
	//getConnectedComponents method - returns lists containing the vertex IDs for each connected component
	public List<List<Integer>> getConnectedComponents() {
		boolean[] visitedArr = new boolean[vertices];
		List<List<Integer>> compArrList = new ArrayList<>();
		
		for (int i = 0; i < vertices; i++) {
			if (!visitedArr[i]) {
				List<Integer> currComponent = new ArrayList<>();
				dfsComponentHelper(i, visitedArr, currComponent);
				compArrList.add(currComponent);  //store the component list
			}
		}
		return compArrList;
	}
	
	public static void main(String[] args) {
		ConnectedComponents graph = new ConnectedComponents(6);
		
		graph.addEdge(0, 1);
		graph.addEdge(1, 2);
		graph.addEdge(3, 4);
		graph.printAdjList();
		System.out.println();
		
		System.out.println("Is Vertex 0 connected to Vertex 2?: " + graph.isConnected(0, 2));
		System.out.println("Is Vertex 0 connected to Vertex 3?: " + graph.isConnected(0, 3));
		System.out.println("Is Vertex 3 connected to Vertex 5?: " + graph.isConnected(3, 5));
		System.out.println();
		
		System.out.println("Total Connected Components: " + graph.countConnectedComponents());
		System.out.println();
		
		System.out.println("Connected Component List: ");
		List<List<Integer>> components = graph.getConnectedComponents();
		
		for (int i = 0; i < components.size(); i++) {
			System.out.println("Component " + (i + 1) + ": " + components.get(i));
		}
	}
}
