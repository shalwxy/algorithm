package inflearn_java_intro.sec09_dfs_bfs_more.p05_coin_exchange;

public class Main {
    public static int[] coin;
    public static int total;
    public static int answer;

    public static void main(String[] args) {
        coin = new int[]{1, 2, 5};
        total = 15;
        answer = Integer.MAX_VALUE;

        solution1(0, 0);
    }

    public static void solution1(int level, int sum) {
        dfs1(level, sum);
        System.out.println(answer);
    }

    public static void dfs1(int level, int sum) {
        if (sum > total || level > answer) {
            return;
        }
        if (sum == total) {
            if (answer > level) {
                answer = level;
            }
        }
        for (int i=coin.length-1; i>=0; i--) {
            dfs1(level+1, sum+coin[i]);
        }
    }

}