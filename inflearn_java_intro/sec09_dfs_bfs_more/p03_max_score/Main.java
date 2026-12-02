package inflearn_java_intro.sec09_dfs_bfs_more.p03_max_score;

public class Main {
    public static int limitTime, maxScore;

    public static void main(String[] args) {
        int[][] arr = new int[][] {
                {10, 5},
                {25, 12},
                {15, 8},
                {6, 3},
                {7, 4},
        };

        solution1(arr);
        System.out.println(maxScore);
    }

    public static void solution1(int[][] arr) {
        limitTime = 20;
        maxScore = Integer.MIN_VALUE;
        dfs1(0, 0, 0, arr);
    }

    public static void dfs1(int idx, int sumScore, int sumTime, int[][] arr) {
        if (limitTime < sumTime) return;
        if (idx == arr[0].length) {
            if (maxScore < sumScore) {
                maxScore = sumScore;
            }
        } else {
            dfs1(idx+1, sumScore+arr[idx][0], sumTime+arr[idx][1], arr);
            dfs1(idx+1, sumScore, sumTime, arr);
        }
    }

}