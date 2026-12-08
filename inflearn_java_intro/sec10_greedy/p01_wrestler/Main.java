package inflearn_java_intro.sec10_greedy.p01_wrestler;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][] arr = new int[][]{
                {172, 67},
                {183, 65},
                {180, 70},
                {170, 72},
                {181, 60},
        };

        System.out.println(solution3(arr));
    }

    public static int solution3(int[][] arr) {
        int answer = 0;

        Arrays.sort(arr, (a, b) -> Integer.compare(b[0], a[0]));
        int weight = Integer.MIN_VALUE;
        for (int i=0; i<arr.length; i++) {
            if  (arr[i][1] > weight) {
                weight = arr[i][1];
                answer++;
            }
        }

        return answer;
    }

    public static int solution2(int[][] arr) { // 틀림
        int answer = arr.length;

        Arrays.sort(arr, (a, b) -> Integer.compare(b[0], a[0]));
        int weight = Integer.MAX_VALUE;
        for (int i=0; i<arr.length; i++) {
            if  (arr[i][1] < weight) {
                weight = arr[i][1];
                answer--;
            }
        }

        return answer;
    }

    public static int solution1(int[][] arr) {
        int answer = 0;

        for (int i=0; i<arr.length; i++) {
            boolean flag = true;
            for (int j=0; j<arr.length; j++) {
                if (i == j) continue;
                if (arr[j][0] > arr[i][0] && arr[j][1] > arr[i][1]) {
                    flag = false;
                }
            }
            if (flag) answer++;
        }

        return answer;
    }
}