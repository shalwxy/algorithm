package inflearn_java_intro.sec09_dfs_bfs_more.p05_coin_exchange;

public class Main {
    public static int[] coin;
    public static int total;
    public static boolean flag;

    public static void main(String[] args) {
        coin = new int[]{1, 2, 5};
        total = 15;

        solution1(0, 0);
    }

    public static void solution1(int level, int sum) {
        dfs1(level, sum);
    }

    public static void dfs1(int level, int sum) {
        if (flag) {
            return;
        }
        if (sum > total) {
            return;
        }
        if (sum == total) {
            System.out.println(level);
            flag = true;
        }
        for (int i=coin.length-1; i>=0; i--) {
            dfs1(level+1, sum+coin[i]);
        }
    }

}