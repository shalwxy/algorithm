package inflearn_java_intro.sec09_dfs_bfs_more.p09_combination_case;

public class Main {
    public static int n;
    public static int r;
    public static int[] arr;

    public static void main(String[] args) {
        n = 4;
        r = 2;
        arr = new int[r];
        solution1(4, 2);
    }

    public static void solution1(int n, int r) {
        dfs1(0, 1);
    }

    public static void dfs1(int level, int k) {
        if (level == r) {
            for (int i=0; i<arr.length; i++) {
                System.out.printf("%d ", arr[i]);
            }
            System.out.println();
            return;
        }
        for (int i=k; i<=n; i++) {
            arr[level] = i;
            dfs1(level+1, i+1);
        }
    }

}