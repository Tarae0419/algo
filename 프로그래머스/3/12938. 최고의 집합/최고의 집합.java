import java.util.*;

class Solution {
    public int[] solution(int n, int s) {
        if (s < n) return new int[]{-1};

        int[] answer = new int[n];

        int quotient = s / n;
        int remainder = s % n;

        Arrays.fill(answer, quotient);

        for(int i = n - remainder; i < n; i++){
            answer[i]++;
        }

        return answer;
    }
}

