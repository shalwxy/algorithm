package inflearn_java_intro.sec08_recursive_tree_graph.p14_shortest_path;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Main {
    public static int n = 5;
    public static int answer = 0;
    public static List<ArrayList<Integer>> adjacency;
    public static int[] check;
    public static int[] distance;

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
        solution1(v, graph);
        for (int i=1; i<=n; i++) {
            System.out.printf("%d : %d\n", i, distance[i]);
        }
    }

    public static void solution1(int v, int[][] graph) {
        adjacency = new ArrayList<>();
        for (int i=0; i<=n; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int i=0; i<graph.length; i++) {
            adjacency.get(graph[i][0]).add(graph[i][1]);
        }
        bfs1(v);
    }

    public static void bfs1(int v) {
        check = new int[n+1];
        distance = new int[n+1];
        Queue<Integer> queue = new LinkedList<>();
        check[v] = 1;
        distance[v] = 0;
        queue.offer(v);
        while (!queue.isEmpty()) {
            int cv = queue.poll();
            for (int nv : adjacency.get(cv)) {
                if (check[nv] == 0) {
                    check[nv] = 1;
                    queue.offer(nv);
                    distance[nv] = distance[cv] + 1;
                }
            }
        }
    }
}