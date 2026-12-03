package inflearn_java_intro.sec09_dfs_bfs_more.p06_permutation;

public class Main {
    public static int m;
    public static int[] arr;
    public static int[] check;
    public static int[] pm;

    public static void main(String[] args) {
        m = 2;
        arr = new int[]{3, 6, 9};
        check = new int[arr.length];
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
            for (int i=0; i<arr.length; i++) {
                if (check[i] == 1) continue;
                pm[k] = arr[i];
                check[i] = 1;
                dfs1(k+1);
                check[i] = 0;
            }
        }
    }

}