package inflearn_java_intro.sec10_greedy.p08_wonderland_prim;

import java.util.*;

public class Main {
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

    public static int solution2(int n, int[][] arr) {
        int answer = 0;

        

        return answer;
    }

    public static int solution1(int n, int[][] arr) {
        int answer = 0;

        List<ArrayList<int[]>> adjacency = new ArrayList();
        for (int i=0; i<=n; i++) {
            adjacency.add(new ArrayList<>());
        }
        for (int i=0; i<arr.length; i++) {
            adjacency.get(arr[i][0]).add(new int[]{arr[i][1], arr[i][2]});
            adjacency.get(arr[i][1]).add(new int[]{arr[i][0], arr[i][2]});
        }

        int[] check = new int[n+1];
        Queue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        pq.offer(new int[]{1, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            if (check[cur[0]] == 1) continue;
            check[cur[0]] = 1;
            answer += cur[1];
            for (int i=0; i<adjacency.get(cur[0]).size(); i++) {
                int[] next = adjacency.get(cur[0]).get(i);
                if (check[next[0]] == 1) continue;
                pq.offer(next);
            }
        }

        return answer;
    }
}

class Edge implements Comparable<Edge> {
    int to;
    int cost;
    public Edge(int to, int cost) {
        this.to = to;
        this.cost = cost;
    }
    @Override
    public int compareTo(Edge e) {
        return this.cost - e.cost;
    }
}