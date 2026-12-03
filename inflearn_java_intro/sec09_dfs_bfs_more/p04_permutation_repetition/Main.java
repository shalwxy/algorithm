package inflearn_java_intro.sec09_dfs_bfs_more.p04_permutation_repetition;

public class Main {
    public static int n;
    public static int m;
    public static int[] pm;

    public static void main(String[] args) {
        n = 3;
        m = 2;
        pm = new int[m];

        solution1(0);
    }

    public static void solution1(int k) {
        dfs1(k);
    }

    public static void dfs1(int k) {
        if (k == m) {
            for (int x : pm) System.out.printf("%d ", x);
            System.out.println();
        } else {
            for (int i=1; i<=n; i++) {
                pm[k] = i;
                dfs1(k+1);
            }
        }
    }

}