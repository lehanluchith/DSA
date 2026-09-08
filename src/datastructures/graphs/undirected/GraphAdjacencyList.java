package datastructures.graphs.undirected;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class GraphAdjacencyList {
	private int vertices;
	private List<List<Integer>> adjList;
	private int edges;
	
	//constructor
	public GraphAdjacencyList(int vertices) {
		this.vertices = vertices;
		this.adjList = new ArrayList<>(vertices);
		this.edges = 0;
		
		for (int i = 0; i < vertices; i++) {
			adjList.add(new ArrayList<>());
		}
	}
	
	//addEdge method
	public void addEdge(int src, int dest) {
		//check if edge already exists to prevent duplicates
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
	
	//getEdges method
	public int getEdges() {
		return edges;
	}
	
	//getVertices method
	public int getVertices() {
		return vertices;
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
	
	//Breadth-First Search (BFS)
	//traversal starting from a given source vertex
	public void bfs(int startVertex) {
		boolean[] visitedArr = new boolean[vertices];
		Queue<Integer> queue = new LinkedList<>();
		
		//mark source vertex as visited and add it to the queue
		visitedArr[startVertex] = true;
		queue.add(startVertex);
		
		System.out.print("BFS Traversal (starting from " + startVertex + "): ");
		
		while (!queue.isEmpty()) {
			int current = queue.poll();  //poll the front vertex from queue
			System.out.print(current + " ");
			
			//traverse all unvisited adjacency vertices
			for (int vertex : adjList.get(current)) {
				
				if (!visitedArr[vertex]) {
					visitedArr[vertex] = true;
					queue.add(vertex);
				}
			}
		}
		System.out.println();
	}
	
	//Depth-First Search (DFS)
	//iterative traversal starting from a given source vertex
	public void dfsIterative(int startVertex) {
		boolean[] visitedArr = new boolean[vertices];
		Stack<Integer> stack = new Stack<>();
		
		stack.push(startVertex);  //push source vertex onto the stack
		
		System.out.print("Iterative DFS Traversal (starting from " + startVertex + "): ");
		
		while (!stack.isEmpty()) {
			int current = stack.pop();  //pop the top vertex from stack
			
			if (!visitedArr[current]) {
				//mark as visited and print the current vertex
				visitedArr[current] = true;
				System.out.print(current + " ");
				
				//push all unvisited adjacency vertices onto the stack
				for (int vertex : adjList.get(current)) {
					if (!visitedArr[vertex]) {
						stack.push(vertex);
					}
				}
			}
		}
		System.out.println();
	}
	
	//recursive traversal starting from a given source vertex
	public void dfsRecursive(int startVertex) {
		boolean[] visitedArr = new boolean[vertices];
		
		System.out.print("Recursive DFS Traversal (starting from " + startVertex + "): ");
		
		dfsHelper(startVertex, visitedArr);
		System.out.println();
		
	}
	
	private void dfsHelper(int  current, boolean[] visitedArr) {
		//mark as visited and print the current vertex
		visitedArr[current] = true;
		System.out.print(current + " ");
		
		List<Integer> neighbors = adjList.get(current);
		
		//iterate through neighbors in REVERSE order to match LIFO stack behavior
		for (int i = neighbors.size() - 1; i >= 0; i--) {
			int vertex = neighbors.get(i);
			if (!visitedArr[vertex]) {
				dfsHelper(vertex, visitedArr);  //recursive call
			}
		}
	}
	
	public static void main(String[] args) {
		GraphAdjacencyList graph = new GraphAdjacencyList(5);
		
		graph.addEdge(0, 1);
		graph.addEdge(0, 2);
		graph.addEdge(1, 2);
		graph.addEdge(2, 3);
		graph.addEdge(3, 0);
		
		graph.printAdjList();
		System.out.println();
		
		graph.removeEdge(0, 2);
		graph.addEdge(2, 4);
		
		graph.printAdjList();
		System.out.println();
		
		graph.bfs(0);
		System.out.println();
		
		graph.dfsIterative(2);
		graph.dfsRecursive(2);
		
	}
}
