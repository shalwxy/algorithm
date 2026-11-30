package inflearn_java_intro.sec08_recursive_tree_graph.p11_adjacency_matrix;

public class Main {
    public static void main(String[] args) {
        int v = 5;
        int[][] graph = {
                {1, 2},
                {1, 3},
                {1, 4},
                {2, 1},
                {2, 3},
                {2, 5},
                {3, 4},
                {4, 2},
                {4, 5},
        };

        int[][] adjacencyMatrix = solution1(v, graph);

        for (int i=0; i<adjacencyMatrix.length; i++) {
            for (int j=0; j<adjacencyMatrix[i].length; j++) {
                System.out.print(adjacencyMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] solution1(int v, int[][] graph) {
        int[][] adjacencyMatrix = new int[v][v];
        for (int i=0; i<graph.length; i++) {
            for (int j=0; j<graph[i].length; j++) {
                adjacencyMatrix[graph[i][0]-1][graph[i][1]-1] = 1;
            }
        }
        return adjacencyMatrix;
    }
}