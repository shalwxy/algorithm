package inflearn_java_intro.sec09_dfs_bfs_more.p08_estimate_seq;

import java.util.Arrays;

public class Main {
    public static int n;
    public static int s;
    public static int[] checkVariable;
    public static int[][] coefficient;
    public static int[] variable;
    public static boolean flag;

    public static void main(String[] args) {
        n = 4;
        s = 16;
        checkVariable = new int[n];
        coefficient = new int[n][n];
        variable = new int[n];

        System.out.println(solution1(n));
        if (solution1(n)) {
            System.out.println(Arrays.toString(variable));
        }
    }

    public static boolean solution1(int n) {
        for (int i=0; i<n; i++) {
            combination(n-1, i);
        }

        permutation(0, 0);

        return flag;
    }

    public static void permutation(int level, int sum) {
        if (level == n) {
            if (sum == s) {
                flag = true;
            }
        }
        for (int i=0; i<n; i++) {
            if (flag) break;
            if (checkVariable[i] == 1) continue;
            variable[level] = i+1;
            checkVariable[i] = 1;
            permutation(level+1, sum+(coefficient[n-1][level]*variable[level]));
            checkVariable[i] = 0;
        }
    }

    public static int combination(int n, int r) {
        if (n == r || r == 0) {
            return coefficient[n][r] = 1;
        }
        if (coefficient[n][r] > 0) {
            return coefficient[n][r];
        }
        return coefficient[n][r] = combination(n-1, r-1) + combination(n-1, r);
    }

}