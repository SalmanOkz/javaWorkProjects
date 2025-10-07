package iqra;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package iqra;

/**
 *
 * @author ayesha.khaliq
 */
import java.util.LinkedList;
import java.util.List;

class Vertex {
    String id;
    List<Edge> neighbors;

    public Vertex(String id) {
        this.id = id;
        this.neighbors = new LinkedList<>();
    }
}

class Edge {
    Vertex destination;
    int weight;

    public Edge(Vertex destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}

class Graph1 {
    List<Vertex> vertices;

    public Graph1() {
        this.vertices = new LinkedList<>();
    }

    public void addVertex(String id) {
        vertices.add(new Vertex(id));
    }

    public void addEdge(String sourceId, String destId, int weight) {
        Vertex source = findVertex(sourceId);
        Vertex dest = findVertex(destId);
        if (source != null && dest != null) {
            source.neighbors.add(new Edge(dest, weight));
        } else {
            System.out.println("Error: Vertex not found.");
        }
    }

    private Vertex findVertex(String id) {
        for (Vertex vertex : vertices) {
            if (vertex.id.equals(id)) {
                return vertex;
            }
        }
        return null;
    }

    public void printGraph() {
        for (Vertex vertex : vertices) {
            System.out.print("Vertex " + vertex.id + " is connected to: ");
            for (Edge neighbor : vertex.neighbors) {
                System.out.print(neighbor.destination.id + "(" + neighbor.weight + ") ");
            }
            System.out.println();
        }
    }
}

public class AdjacencyListExample {
    public static void main(String[] args) {
        Graph1 graph = new Graph1();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "C", 4);
        graph.addEdge("B", "C", 2);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "D", 1);

        System.out.println("Adjacency List Representation of the Graph:");
        graph.printGraph();
    }
}
