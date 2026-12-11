package inflearn_java_intro.sec10_greedy.p06_friend;

import java.util.*;

public class Main {
    public static int[] unf;

    public static void main(String[] args) {
        int n = 9;

        int[][] arr = new int[][]{
                {9, 7},
                {1, 2},
                {2, 3},
                {3, 4},
                {1, 5},
                {6, 7},
                {7, 8},
                {8, 9},
        };

        int[][] question = new int[][]{
                {3, 8},
        };

        System.out.println(solution2(n, arr, question));
    }

    public static String solution2(int n, int[][] arr, int[][] question) {
        unf = new int[n+1];
        for (int i=1; i<=n; i++) unf[i] = i;
        for (int i=0; i<arr.length; i++) union2(arr[i][0], arr[i][1]);
        int fa = question[0][0];
        int fb = question[0][1];

        return fa == fb ? "YES" : "NO";
    }

    // 두 원소의 대표 원소가 다른 경우, 한 개를 선택해서 대표원소로 함
    public static void union2(int a, int b) {
        int fa = find2(a);
        int fb = find2(b);
        if (fa != fb) unf[fa] = fb;
    }

    // 대표 원소 찾기
    public static int find2(int v) {
        if (v==unf[v]) return unf[v];
        else return unf[v]= find2(unf[v]);
    }

    public static String solution1(int n, int[][] arr, int[][] question) { // 틀림
        String answer = "NO";

        List<Set<Integer>> listSet =  new ArrayList<>();
        listSet.add(new HashSet<>());
        listSet.get(0).add(arr[0][0]);
        listSet.get(0).add(arr[0][1]);

        for (int i=1; i<arr.length; i++) {
            boolean flag = false;
            for (int j=0; j<listSet.size(); j++) {
                if (listSet.get(j).contains(arr[i][0])) {
                    listSet.get(j).add(arr[i][1]);
                    flag = true;
                } else if (listSet.get(j).contains(arr[i][1])) {
                    listSet.get(j).add(arr[i][0]);
                    flag = true;
                }
            }
            if (!flag) {
                listSet.add(new HashSet<>());
                listSet.get(listSet.size()-1).add(arr[i][0]);
                listSet.get(listSet.size()-1).add(arr[i][1]);
            }
        }

        for (int i=0; i<listSet.size(); i++) {
            if (listSet.get(i).contains(question[0][0]) &&  listSet.get(i).contains(question[0][1])) {
                answer = "YES";
            }
        }

        return answer;
    }
}