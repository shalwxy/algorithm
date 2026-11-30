package inflearn_java_intro.sec08_recursive_tree_graph.p13_route_navigation_array_list;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static int n = 5;
    public static int answer = 0;
    public static List<ArrayList<Integer>> adjacency;
    public static int[] check;

    public static void main(String[] args) {
        int v = 1;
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
        adjacency = new ArrayList<>();
        for (int i=0; i<=n; i++) {
            adjacency.add(new ArrayList<>());
        }
        check = new int[n+1];
        for (int i=0; i<graph.length; i++) {
            adjacency.get(graph[i][0]).add(graph[i][1]);
        }
        check[v] = 1;
        dfs1(v);
        return answer;
    }

    public static void dfs1(int v) {
        if (v == n) {
            answer++;
        }
        else {
            for (int nv :  adjacency.get(v)) {
                if (check[nv] == 0) {
                    check[nv] = 1;
                    dfs1(nv);
                    check[nv] = 0;
                }
            }
        }
    }
}