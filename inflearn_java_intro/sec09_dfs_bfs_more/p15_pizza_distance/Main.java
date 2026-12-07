package inflearn_java_intro.sec09_dfs_bfs_more.p15_pizza_distance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static int[][] arr;

    // 아래는 solution2에서만 사용
    public static int m, answer = Integer.MAX_VALUE;
    public static int[] combination;
    public static List<Point> home, pizza;


    public static void main(String[] args) {
        arr = new int[][]{
                {0, 1, 2, 0},
                {1, 0, 2, 1},
                {0, 2, 1, 2},
                {2, 0, 1, 2}
        };
        m = 4;

        System.out.println(solution2(arr));
    }

    public static int solution2(int[][] arr) {
        home = new ArrayList<>();
        pizza = new ArrayList<>();

        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                if (arr[i][j]==1) {
                    home.add(new Point(i, j));
                } else if (arr[i][j]==2) {
                    pizza.add(new Point(i, j));
                }
            }
        }
        combination = new int[m];
        dfs2(0, 0);

        return answer;
    }

    public static void dfs2(int level, int s) {
        if (level == m) {
            int sum = 0;
            for (Point p : home) {
                int distance = Integer.MAX_VALUE;
                for (int i : combination) {
                    distance = Math.min(distance, Math.abs(p.x - pizza.get(i).x) + Math.abs(p.y - pizza.get(i).y));
                }
                sum += distance;
            }
            answer = Math.min(sum, answer);
            return;
        }
        for (int i=s; i<pizza.size(); i++) {
            combination[level] = i;
            dfs2(level+1, i+1);
        }
    }

    public static int solution1(int[][] arr) {
        List<Point> home = new ArrayList<>();
        List<Point> pizza = new ArrayList<>();
        List<Integer> distance = new ArrayList<>();

        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[i].length; j++) {
                if (arr[i][j]==1) {
                    home.add(new Point(i, j));
                } else if (arr[i][j]==2) {
                    pizza.add(new Point(i, j));
                }
            }
        }

        for (int i=0; i<home.size(); i++) {
            int distanceMin = Integer.MAX_VALUE;
            for (int j=0; j<pizza.size(); j++) {
                int distanceTmp = Math.abs(home.get(i).x-pizza.get(j).x) + Math.abs(home.get(i).y-pizza.get(j).y);
                if (distanceMin > distanceTmp) {
                    distanceMin = distanceTmp;
                }
            }
            distance.add(distanceMin);
        }

        return distance.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

}

class Point {
    int x;
    int y;
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}