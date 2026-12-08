package inflearn_java_intro.sec10_greedy.p04_priority_queue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) {
        int[][] arr = new int[][]{
                {50, 2},
                {20, 1},
                {40, 2},
                {60, 3},
                {30, 3},
                {30, 1},
        };

        System.out.println(solution2(arr));
    }

    public static int solution2(int[][] arr) {
        int answer = 0;

        Arrays.sort(arr, Comparator.<int[]>comparingInt(a -> a[1]).reversed());
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        int max = arr[0][1];
        int j=0;
        for (int i=max; i>=1; i--) {
            for (; j<arr.length; j++) {
                if (arr[j][1] < i) break;
                pq.offer(arr[j][0]);
            }
            if (!pq.isEmpty()) {
                answer += pq.poll();
            }
        }

        return answer;
    }

    public static int solution1(int[][] arr) {
        int answer = 0;

        Arrays.sort(arr, Comparator.<int[]>comparingInt(a -> a[1]).reversed());
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        int max = arr[0][1];
        for (int i=0; i<arr.length; i++) {
            if (max == arr[i][1]) {
                pq.offer(arr[i][0]);
            } else {
                int cnt = max-arr[i][1] != 0 ? max-arr[i][1] : arr[i][1];
                for (int j=0; j<cnt; j++) {
                    if (!pq.isEmpty()) {
                        answer += pq.poll();
                    }
                }
                max = arr[i][1];
                pq.offer(arr[i][0]);
            }
        }
        for (int i=0; i<max; i++) {
            answer += pq.poll();
        }

        return answer;
    }
}