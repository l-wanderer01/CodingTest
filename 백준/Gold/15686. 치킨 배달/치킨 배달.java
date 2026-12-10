import java.util.*;
import java.io.*;

public class Main {
    static int N, M, answer;
    static List<int[]> house, chicken;
    static int[] candidate;
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        
        house = new ArrayList<>();
        chicken = new ArrayList<>();
        candidate = new int[M];
        answer = Integer.MAX_VALUE;
        
        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine(), " ");

            for(int c = 0; c < N; c++) {
                int cur = Integer.parseInt(st.nextToken());
                if (cur == 1) house.add(new int[]{r, c});
                else if (cur == 2) chicken.add(new int[]{r, c});
            }
        }

        // System.out.println(chicken.size());
        // M이랑 치킨집 개수가 같은 경우는 조합을 만들지 않고 결과 뽑는다.
        combine(0, 0);
        // if (M == chicken.size()) {
        //     calcChickenDistance();
        // }
        // // // 남을 수 있는 최대 치킨집 후보를 돌린다.
        // else {
        //     combine(0, 0);
        // }

        System.out.print(answer);
    }

    // // 치킨집 조합 만들기
    static void combine(int start, int cnt) {
        if (cnt == M) {
            // 치킨집 최소거리 구하는 함수 돌리기
            calcChickenDistance();
            return;
        }

        for (int i = start; i < chicken.size(); i++) {
            // if (visited[i]) continue;
            // visited[i] = true;
            candidate[cnt] = i;
            combine(i+1, cnt+1);
            // visited[i] = false;
        }
    }

    static void calcChickenDistance() {
        int sum = 0;
        for (int i = 0; i < house.size(); i++) {
            int minDistance = Integer.MAX_VALUE;
            for (int idx : candidate) {
                int distance = calcDistance(
                    house.get(i)[0],
                    house.get(i)[1],
                    chicken.get(idx)[0],
                    chicken.get(idx)[1]
                );
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
            sum += minDistance;
        }
        if (answer > sum) answer = sum;
    }
    
    // 멘헤튼 거리 계산
    static int calcDistance(int r1, int c1, int r2, int c2) {
        return Math.abs(r1-r2) + Math.abs(c1-c2);
    }
}

// 치킨집 위치를 인덱스로 다 뽑아 놓는다. 그리고 얘네로 조합을 만든다.

// M이랑 치킨 집 개수가 같은 경우