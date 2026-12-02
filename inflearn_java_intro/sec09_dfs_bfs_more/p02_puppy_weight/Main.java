package inflearn_java_intro.sec09_dfs_bfs_more.p02_puppy_weight;

public class Main {
    public static int limit, max;

    public static void main(String[] args) {
        int[] arr = new int[] {81, 58, 42, 33, 61};

        solution1(arr);
        System.out.println(max);
    }

    public static void solution1(int[] arr) {
        limit = 259;
        max = Integer.MIN_VALUE;
        dfs1(0, 0, arr);
    }

    public static void dfs1(int idx, int sum, int[] arr) {
        if (limit <= sum) return;
        if (idx == arr.length) {
            if (max < sum) {
                max = sum;
            }
        } else {
            dfs1(idx+1, sum+arr[idx], arr);
            dfs1(idx+1, sum, arr);
        }
    }

}