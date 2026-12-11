package inflearn_java_intro.sec10_greedy.p07_wonderland_kruskal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static int[] unf;

    public static void main(String[] args) {
        int n = 9;

        int[][] arr = new int[][]{
                {1, 2, 12},
                {1, 9, 25},
                {2, 3, 10},
                {2, 8, 17},
                {2, 9, 8},
                {3, 4, 18},
                {3, 7, 55},
                {4, 5, 44},
                {5, 6, 60},
                {5, 7, 38},
                {7, 8, 35},
                {8, 9, 15},
        };

        System.out.println(solution1(n, arr));
    }

    public static int solution1(int n, int[][] arr) {
        int answer = 0;

        unf = new int[n+1];
        for (int i=1; i<=n; i++) unf[i] = i;

        List<Edge> graph = new ArrayList<>();
        for (int i=0; i<arr.length; i++) {
            graph.add(new Edge(arr[i][0], arr[i][1], arr[i][2]));
        }
        Collections.sort(graph);

        for (Edge edge : graph) {
            if (find1(edge.vex1) == find1(edge.vex2)) {
                continue;
            }
            union1(edge.vex1, edge.vex2);
            answer += edge.cost;
        }

        return answer;
    }

    public static void union1(int a, int b) {
        int fa = find1(a);
        int fb = find1(b);
        if (fa != fb) unf[fa] = fb;
    }

    public static int find1(int v) {
        if (v == unf[v]) return unf[v];
        return unf[v] = find1(unf[v]);
    }
}

class Edge implements Comparable<Edge> {
    int vex1;
    int vex2;
    int cost;
    public Edge(int vex1, int vex2, int cost) {
        this.vex1 = vex1;
        this.vex2 = vex2;
        this.cost = cost;
    }
    @Override
    public int compareTo(Edge e) {
        return cost - e.cost;
    }
}