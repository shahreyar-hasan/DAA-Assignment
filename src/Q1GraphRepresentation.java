import java.util.*;

public class Q1GraphRepresentation {
    public static void main(String[] args) {
        int vertices = 4;

        int[][] matrix = new int[vertices][vertices];

        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (i != j) {
                    matrix[i][j] = 1;
                    adjList.get(i).add(j);
                }
            }
        }

        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nAdjacency List:");
        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + adjList.get(i));
        }
    }
}