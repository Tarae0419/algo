import java.util.*;

class Solution {
    public int solution(int[][] scores) {
        int whSum = scores[0][0] + scores[0][1];
        int whA = scores[0][0];
        int whB = scores[0][1];
        int maxB = 0;
        int count = 1;
        
        Arrays.sort(scores, (a, b) -> {
            if(a[0] == b[0]){
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(b[0], a[0]);
        });
        
        for(int i = 0; i < scores.length; i++){
            if(scores[i][0] > whA && scores[i][1] > whB) return -1;    
            if(scores[i][1] < maxB) continue;
            maxB = scores[i][1];         
            if(scores[i][0] + scores[i][1] > whSum) count++;
        }
        
        return count;
    }
}