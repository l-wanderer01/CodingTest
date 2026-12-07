class Solution {
    static int length, answer;
    static int[][] dungeons;
    
    public int solution(int k, int[][] dungeons) {
        // this.k = k;
        this.dungeons = dungeons;
        
        answer = -1;
        length = dungeons.length;
        
        // visited 배열 (방문 처리를 위함)
        boolean[] visited = new boolean[length];
        
        dfs(visited, 0, k);
        
        return answer;
    }
    
    public void dfs(boolean[] visited, int cnt, int k) {
        // System.out.println(visited + " | [cnt]: " + cnt);
        if (cnt == length) {
            answer = cnt;
            return;
        }
        // System.out.println("[cnt]: " + cnt + " [k]: " + k);
        for (int i = 0; i < length; i++) {
            if (visited[i]) continue;
            // 던전 입장 안되면 종료
            if (dungeons[i][0] > k) {
                answer = answer < cnt ? cnt : answer;
                // System.out.println(k);
                continue;
            }
            
            // 방문 여부 확인
            // if (!visited[i]) {
                // 방문 처리
            visited[i] = true;
            // 재귀 (++ 연산이 아닌 +1한 값을 넘겨야 한다.)
            dfs(visited, cnt+1, k - dungeons[i][1]);
            // 방문 해제
            visited[i] = false;
            // }
        }
    }
}

// 입력: 1~5000, 8
// 모든 조합 다 찾아서 최대 탐색 가능 던전 개수 출력

// 순열을 돌려야 한다.