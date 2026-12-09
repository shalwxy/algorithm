package inflearn_java_intro.sec10_greedy.p05_dijkstra;

import java.util.*;

public class Main {
    public static int[][] distance1;
    public static int[] distance2;

    public static void main(String[] args) {
        int[][] arr = new int[][]{
                {0, 12, 4, 0, 0, 0},
                {2, 0, 5, 0, 5, 0},
                {0, 0, 0, 5, 0, 0},
                {0, 2, 0, 0, 5, 0},
                {0, 0, 0, 0, 0, 0},
                {0, 0, 0, 5, 0, 0},
        };

        solution1(arr);
        for (int i=0; i<arr.length; i++) {
            System.out.printf("%s ", distance1[i][0] != Integer.MAX_VALUE ? distance1[i][0] : "M");
        }
        System.out.println();

        List<ArrayList<Edge>> graph = new ArrayList<>();
        for (int i=0; i<arr.length; i++) {
            graph.add(new ArrayList<Edge>());
            for (int j=0; j<arr[i].length; j++) {
                if (arr[i][j] == 0) continue;
                graph.get(i).add(new Edge(j, arr[i][j]));
            }
        }
        solution2(graph);
        for (int i=0; i<arr.length; i++) {
            System.out.printf("%s ", distance2[i] != Integer.MAX_VALUE ? distance2[i] : "M");
        }
        System.out.println();
    }

    public static void solution2(List<ArrayList<Edge>> graph) {
        distance2 = new int[graph.size()];
        Arrays.fill(distance2, Integer.MAX_VALUE);

        bfs2(graph, 0);
    }

    public static void bfs2(List<ArrayList<Edge>> graph, int v) {
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.offer(new Edge(v, 0));
        distance2[v] = 0;
        while (!pq.isEmpty()) {
            Edge cur = pq.poll();
            int now = cur.vex;
            int nowCost = cur.cost;
            if (nowCost > distance2[now]) continue;
            for (Edge edge : graph.get(now)) {
                if (distance2[edge.vex] > nowCost + edge.cost) {
                    distance2[edge.vex] = nowCost + edge.cost;
                    pq.offer(new Edge(edge.vex, nowCost + edge.cost));
                }
            }
        }
    }

    public static void solution1(int[][] arr) {
        distance1 = new int[arr.length][2];

        for (int i=0; i<arr.length; i++) {
            if (i == 0) {
                distance1[i][0] = 0;
                distance1[i][1] = 1;
            } else {
                distance1[i][0] = Integer.MAX_VALUE;
            }
        }

        bfs1(new Edge(0, 0), arr);
    }

    public static void bfs1(Edge d, int[][] arr) {
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.offer(d);
        while (!pq.isEmpty()) {
            int size = pq.size();
            for (int i=0; i<size; i++) {
                Edge cur = pq.poll();
                distance1[cur.vex][1] = 1;
                for (int j=0; j<arr[cur.vex].length; j++) {
                    if (distance1[j][1] == 1) continue;
                    if (arr[cur.vex][j] == 0) continue;
                    distance1[j][0] =  Math.min(distance1[j][0], distance1[cur.vex][0]+arr[cur.vex][j]);
                    pq.offer(new Edge(j, distance1[j][0]));
                }
            }
        }
    }
}

class Edge implements Comparable<Edge> {
    int vex;
    int cost;
    public Edge(int vex, int cost) {
        this.vex = vex;
        this.cost = cost;
    }
    @Override
    public int compareTo(Edge o) {
        return Integer.compare(cost, o.cost);
    }
}