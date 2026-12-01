import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long answer = 0;
        
        Arrays.sort(times);
        
        answer = times[0]*n;
        
        // 상한
        long max = (long) times[0]*n; // 타입 변환
        // 하한
        long min = times[0];
        
        long mid = (min + max)/2;
        long count = 0;
        while(min < mid) {
            for (int i = 0; i < times.length; i++) {
                count += mid/times[i];
            }
            if (count >= n) {
                max = mid;
            }
            else {
                min = mid;
            }
            mid = (min + max)/2;
            count = 0;
        }
        System.out.println("[max]: " + max + " [min]: " + min + " [count]: " + count);
        answer = max;
        
        return answer;
    }
}

// 모든 사람이 가장 짧게 걸리는 심사 시간
// N의 시간만에 계산이 끝나야한다.

// n명을 심사하는 최소 시간? => 시간이 T분일 때, 최대 몇명을 심사할 수 있는가.
/*
T 상한 : time[0] * n
T 하한 : time[0]
*/

/*
정렬
[0]번 인덱스에 n을 다 몰아버린다.
이 상태에서 걸리는 시간을 구한다.
그 다음 지금 인덱스의 몰아넣은 수에서 1을 빼서 다음 인덱스에 1을 할당
이를 (최솟값이 계속 줄어들면서 인덱스를 넘치지 않을때까지 반복.)

*/