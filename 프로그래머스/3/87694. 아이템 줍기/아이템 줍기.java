import java.util.*;

class Solution {
    int[][] map = new int[102][102];
    boolean[][] visited = new boolean[102][102];
    int[] dx = {1, -1, 0, 0};
    int[] dy = {0, 0, 1, -1};
    
    public int solution(int[][] rectangle, int characterX, int characterY, int itemX, int itemY) {
        for(int[] r : rectangle){
            for(int x = r[0] * 2; x <= r[2] * 2; x++){
                for(int y = r[1] * 2; y <= r[3] * 2; y++){
                    map[x][y] = 1;
                }
            }
        }

        for(int[] r : rectangle){
            for(int x = r[0] * 2 + 1; x < r[2] * 2; x++){
                for(int y = r[1] * 2 + 1; y < r[3] * 2; y++){
                    map[x][y] = 0;
                }
            }
        }
                return bfs(characterX * 2, characterY * 2, itemX * 2, itemY * 2) / 2;
    }
    
    private int bfs(int startX, int startY, int targetX, int targetY){
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{startX, startY, 0});
        visited[startX][startY] = true;

        while(!queue.isEmpty()){
            int[] cur = queue.poll();

            int x = cur[0];
            int y = cur[1];
            int distance = cur[2];

            if(x == targetX && y == targetY) return distance;

            for(int i = 0; i < 4; i++){
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || ny < 0 || nx >= 102 || ny >= 102) continue;

                if(visited[nx][ny]) continue;

                if(map[nx][ny] != 1) continue;

                visited[nx][ny] = true;
                queue.offer(new int[]{nx, ny, distance + 1});
            }
        }

        return -1;
    }
}