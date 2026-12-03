package inflearn_java_intro.sec09_dfs_bfs_more.p07_combination;

public class Main {
    public static int[][] check;

    public static void main(String[] args) {
        int n = 5;
        int r = 3;
        check = new int[n+1][r+1];
        System.out.println(solution1(n, r));
    }

    public static int solution1(int n, int r) {
        return dfs1(n, r);
    }

    public static int dfs1(int n, int r) {
        if (n == r || r == 0) {
            return 1;
        }
        if (check[n][r] > 0) {
            return check[n][r];
        }
        return check[n][r] = dfs1(n-1, r-1) + dfs1(n-1, r);
    }

}