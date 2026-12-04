package inflearn_java_intro.sec09_dfs_bfs_more.p12_tomato_box;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static int[][] arr;
    public static int[][] arrRefined;
    public static int[][] direction;
    public static Queue<Point> queue = new LinkedList<>();

    public static void main(String[] args) {
        arr = new int[][]{
                {0, 0, -1, 0, 0, 0},
                {0, 0, 1, 0, -1, 0},
                {0, 0, -1, 0, 0, 0},
                {0, 0, 0, 0, -1, 1},
        };

        System.out.println(solution1(arr));
    }

    public static int solution1(int[][] arr) {
        arrRefined = new int[arr.length+2][arr[0].length+2];
        for (int i=0; i<arrRefined.length; i++) {
            for (int j=0; j<arrRefined[0].length; j++) {
                if (i==0 || i==arrRefined.length-1 || j==0 || j==arrRefined[0].length-1) arrRefined[i][j] = -1;
            }
        }
        for (int i=0; i<arr.length; i++) {
            int init = 1;
            for (int j=0; j<arr[0].length; j++) {
                init *= arrRefined[i+1][j+1] = arr[i][j];
                if (arr[i][j] == 1) {
                    queue.offer(new Point(i+1, j+1));
                }
            }
            if (init != 0) {
                return 0;
            }
        }
        direction = new int[][]{
                {1, 0},
                {0, 1},
                {-1, 0},
                {0, -1},
        };
        return bfs1();
    }

    public static int bfs1() {
        int level = 0;
        while(!queue.isEmpty()) {
            int check = 1;
            for (int j=0; j<arrRefined.length; j++) {
                for (int k=0; k<arrRefined[0].length; k++) {
                    check *= arrRefined[j][k];
                }
            }
            if (check != 0) return level;
            int size = queue.size();
            for (int i=0; i<size; i++) {
                Point cur = queue.poll();
                for (int j=0; j<direction.length; j++) {
                    int nx =  cur.x + direction[j][0];
                    int ny = cur.y + direction[j][1];
                    if (arrRefined[nx][ny] != 0) {
                        continue;
                    }
                    queue.offer(new Point(nx, ny));
                    arrRefined[nx][ny] = 1;
                }
            }
            level++;
        }
        return -1;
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