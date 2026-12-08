package inflearn_java_intro.sec10_greedy.p02_meeting_room;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        int[][] arr = new int[][]{
                {1, 4},
                {2, 3},
                {3, 5},
                {4, 6},
                {5, 7},
        };

        System.out.println(solution1(arr));
    }

    public static int solution1(int[][] arr) {
        int answer = 0;

        Arrays.sort(arr, Comparator.<int[]>comparingInt(a -> a[1])
                .thenComparingInt(a -> a[0]));
        int endTime = Integer.MIN_VALUE;
        for (int i=0; i<arr.length; i++) {
            if (arr[i][0] >= endTime) {
                endTime = arr[i][1];
                answer++;
            }
        }

        return answer;
    }
}