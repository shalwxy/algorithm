package inflearn_java_intro.sec10_greedy.p03_wedding;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[][] arr = new int[][]{
                {14, 18},
                {12, 15},
                {15, 20},
                {20, 30},
                {5, 14},
        };

        System.out.println(solution2(arr));
    }

    public static int solution2(int[][] arr) {
        int answer = Integer.MIN_VALUE;
        int cnt = 0;

        List<Time> list = new ArrayList<>();

        for (int i=0; i<arr.length; i++) {
            list.add(new Time(arr[i][0], 's'));
            list.add(new Time(arr[i][1], 'e'));
        }

        Collections.sort(list);
        for (Time time : list) {
            if (time.state == 's') {
                cnt++;
            } else {
                cnt--;
            }
            answer = Math.max(answer, cnt);
        }

        return answer;
    }

    public static int solution1(int[][] arr) {
        int answer = Integer.MIN_VALUE;
        int cnt = 0;

        int[] startTime = new int[arr.length];
        int[] endTime = new int[arr.length];

        for (int i=0; i<arr.length; i++) {
            startTime[i] = arr[i][0];
            endTime[i] = arr[i][1];
        }

        Arrays.sort(startTime);
        Arrays.sort(endTime);

//        Arrays.sort(arr, Comparator.<int[]>comparingInt(a -> a[0])
//                .thenComparingInt(a -> a[1]));

        for (int i=0; i<72; i++) {
            for (int j=0; j<arr.length; j++) {
                if (startTime[j] == i) cnt++;
                if (endTime[j] == i) cnt--;
            }
            answer = Math.max(answer, cnt);
        }

        return answer;
    }
}

class Time implements Comparable<Time> {
    public int time;
    public char state;
    Time(int time, char state) {
        this.time = time;
        this.state = state;
    }
    @Override
    public int compareTo(Time o) {
        if (this.time == o.time) return this.state - o.state;
        return this.time - o.time;
    }
}