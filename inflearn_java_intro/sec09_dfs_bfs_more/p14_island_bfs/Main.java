package inflearn_java_intro.sec09_dfs_bfs_more.p14_island_bfs;

import java.util.Queue;
import java.util.LinkedList;

public class Main {
    public static int[][] arr;
    public static int[][] arrRefined;
    public static int[][] direction;
    public static int answer;
    public static Queue<Point> queue = new LinkedList<Point>();

    public static void main(String[] args) {
        arr = new int[][]{
                {1, 1, 0, 0, 0, 1, 0},
                {0, 1, 1, 0, 1, 1, 0},
                {0, 1, 0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0, 1, 1},
                {1, 1, 0, 1, 1, 0, 0},
                {1, 0, 0, 0, 1, 0, 0},
                {1, 0, 1, 0, 1, 0, 0},
        };

        solution1(arr);
        System.out.println(answer);
    }

    public static void solution1(int[][] arr) {
        arrRefined = new int[arr.length+2][arr[0].length+2];
        for (int i=0; i<arrRefined.length; i++) {
            for (int j=0; j<arrRefined[0].length; j++) {
                if (i==0 || i==arrRefined.length-1 || j==0 || j==arrRefined[0].length-1) {
                    arrRefined[i][j] = 0;
                }
            }
        }
        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[0].length; j++) {
                arrRefined[i+1][j+1] = arr[i][j];
            }
        }
        direction = new int[][]{
                {0, 1},
                {0, -1},
                {-1, -1},
                {-1, 0},
                {-1, 1},
                {1, 0},
                {1, -1},
                {1, 1},
        };

        for (int i=1; i<arrRefined.length-1; i++) {
            for (int j=1; j<arrRefined[0].length-1; j++) {
                if (arrRefined[i][j] == 1) {
                    answer++;
                    bfs1(i, j);
                }
            }
        }
    }

    public static void bfs1(int i, int j) {
        if (arrRefined[i][j] == 0) {
            return;
        }
        queue.add(new Point(i, j));
        while (!queue.isEmpty()) {
            Point p = queue.poll();
            arrRefined[p.x][p.y] = 0;
            for (int k=0; k<direction.length; k++) {
                int nx = p.x + direction[k][0];
                int ny = p.y + direction[k][1];
                if (arrRefined[nx][ny] == 0) {
                    continue;
                }
                queue.add(new Point(nx, ny));
            }
        }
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