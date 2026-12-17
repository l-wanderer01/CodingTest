import java.util.*;
import java.io.*;

public class Main {
    static String[][] map;
    static int answer = 1, R, C;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        
        // 1. map 정보 저장
        map = new String[R][C];
        for (int r = 0; r < R; r++) {
            String row = br.readLine();
            for (int c = 0; c < C; c++) {
                map[r][c] = row.charAt(c) + "";
            }
        }

        // 2. 0,0 부터 시작
        findAlpha(0, 0, map[0][0]);
        // 3. 4방 탐색
        //    1. 배열 범위를 벗어나지 않는지 체크
        //    2. 중복되는 알파벳인지 체크
        //    3. 지금 위치의 알파벳 추가
        //    4. String 길이와 max length 비교
        //    5. 재귀
        //    6. String 마지막에 붙인 알파벳 제거
        // 4. max_length 길이 출력
        System.out.println(answer);
    }

    static void findAlpha(int r, int c, String alpha) {
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];
            //    1. 배열 범위를 벗어나지 않는지 체크
            if (!isInRange(nr, nc)) continue;
            //    2. 중복되는 알파벳인지 체크
            if (alpha.contains(map[nr][nc])) continue;
            //    3. 지금 위치의 알파벳 추가
            alpha += map[nr][nc];
            //    4. String 길이와 max length 비교
            int length = alpha.length();
            // System.out.println("length: " + length);
            answer = Math.max(answer, length);
            //    5. 재귀
            findAlpha(nr, nc, alpha);
            //    6. String 마지막에 붙인 알파벳 제거
            alpha = alpha.substring(0, length - 1);
        }
    }

    static boolean isInRange(int r, int c) {
         return (r >= 0 && r < R && c >= 0 && c < C);
    }
}

/*
풀기 시작 시간: 12.17 (목), 오전 11시 26분
제출: 12.17 (목), 오후 12시 15분

1. [문제 재정의]
- 주어지는 것: 맵 크기 및 정보, 시작 위치
- 구해야하는 것: 단어 중복없이 갈 수 있는 길의 최대 길이
- 조건: 상하좌우 이동 가능

2. [제약 조건]
- 입력 크기 : R * C = 20*20
- 제한 시간 : 2초
- 목표 알고리즘 시간 복잡도 : O(N^4)까지 여유있음

3. [해결 방법]
- 알고리즘: DFS (백트래킹)
- 사용 이유: 각 위치마다 4방 탐색하고 갈 수 있는 길 끝까지 가봐야하니까 지금까지 왔던 경로를 저장해야하고 한 방향 탐색을 끝냈을 때, 다른 방향 탐색을 진행해야하므로 백트래킹 선택
- 사용할 자료구조: 2차원 배열, String (중복 검사)
- 예상 시간 복잡도: 20^4 = 대략 160000

4. [수도 코드]
1. map 정보 저장
2. 0,0 부터 시작
3. 4방 탐색
    1. 배열 범위를 벗어나지 않는지 체크
    2. 중복되는 알파벳인지 체크
    3. 지금 위치의 알파벳 추가
    4. String 길이와 max length 비교
    5. 재귀
    6. String 마지막에 붙인 알파벳 제거
4. max_length 길이 출력

*/