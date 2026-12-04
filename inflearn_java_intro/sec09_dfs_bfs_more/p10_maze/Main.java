package inflearn_java_intro.sec09_dfs_bfs_more.p10_maze;

public class Main {
    public static int[][] arr;
    public static int[][] arrRefined;
    public static int[][] direction;
    public static int answer;

    public static void main(String[] args) {
        arr = new int[][]{
                {0, 0, 0, 0, 0, 0, 0},
                {0, 1, 1, 1, 1, 1, 0},
                {0, 0, 0, 1, 0, 0, 0},
                {1, 1, 0, 1, 0, 1, 1},
                {1, 1, 0, 0, 0, 0, 1},
                {1, 1, 0, 1, 1, 0, 0},
                {1, 0, 0, 0, 0, 0, 0},
        };

        solution1(arr);
        System.out.println(answer);
    }

    public static void solution1(int[][] arr) {
        arrRefined = new int[arr.length+2][arr[0].length+2];
        for (int i=0; i<arrRefined.length; i++) {
            for (int j=0; j<arrRefined[0].length; j++) {
                if (i==0 || i==arrRefined.length-1 || j==0 || j==arrRefined[0].length-1) arrRefined[i][j] = 1;
            }
        }
        for (int i=0; i<arr.length; i++) {
            for (int j=0; j<arr[0].length; j++) {
                arrRefined[i+1][j+1] = arr[i][j];
            }
        }
        direction = new int[][]{
                {1, 0},
                {0, 1},
                {-1, 0},
                {0, -1},
        };
        arrRefined[1][1] = 1;
        dfs1(1, 1);
    }

    public static void dfs1(int i, int j) {
        if (i == arr.length && j == arr[0].length) {
            answer++;
            return;
        }
        for (int k=0; k<direction.length; k++) {
            int nx = i+direction[k][0];
            int ny = j+direction[k][1];
            if (arrRefined[nx][ny] ==  1) {
                continue;
            }
            arrRefined[nx][ny] = 1;
            dfs1(nx, ny);
            arrRefined[nx][ny] = 0;
        }
    }

}