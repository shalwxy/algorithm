package inflearn_java_intro.sec08_recursive_tree_graph.p12_route_navigation;

public class Main {
    public static int n = 5;
    public static int answer = 0;
    public static int[][] adjacencyMatrix;
    public static int[] check;

    public static void main(String[] args) {
        int v = 0;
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
        System.out.println(solution1(v, graph));
    }

    public static int solution1(int v, int[][] graph) {
        adjacencyMatrix = new int[n][n];
        check = new int[n];
        for (int i=0; i<graph.length; i++) {
            for (int j=0; j<graph[i].length; j++) {
                adjacencyMatrix[graph[i][0]-1][graph[i][1]-1] = 1;
            }
        }
        check[0] = 1;
        dfs1(0);
        return answer;
    }

    public static void dfs1(int v) {
        if (v == n-1) {
            answer++;
        }
        else {
            for (int i=0; i<n; i++) {
                if (adjacencyMatrix[v][i] == 1 && check[i] == 0) {
                    check[i] = 1;
                    dfs1(i);
                    check[i] = 0;
                }
            }
        }
    }
}