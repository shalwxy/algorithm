package inflearn_java_intro.sec09_dfs_bfs_more.p01_subset_same_sum;

public class Main {
    public static String answer = "NO";
    public static int total = 0;
    public static boolean flag = false;

    public static void main(String[] args) {
        int[] arr = new int[] {1, 3, 5, 6, 7, 10};

        solution1(arr);
        System.out.println(answer);
    }

    public static void solution1(int[] arr) {
        for (int i=0; i<arr.length; i++) {
            total += arr[i];
        }
        dfs1(0, 0, arr);
    }

    public static void dfs1(int idx, int sum, int[] arr) {
        if (flag) return;
        if (sum > total/2) return;
        if (idx == arr.length) {
            if ((total-sum) == sum) {
                answer = "YES";
                flag = true;
            }
        } else {
            dfs1(idx+1, sum+arr[idx], arr);
            dfs1(idx+1, sum, arr);
        }
    }

}