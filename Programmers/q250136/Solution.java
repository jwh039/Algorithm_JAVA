package Programmers.q250136;

// 석유 시추

import java.util.*;

class Solution {
    int[] dx = {-1, 0, 0, 1};
    int[] dy = {0, -1, 1, 0};
    boolean[][] visited;
    int[] ans_arr;
    int R;
    int C;
    
    public int solution(int[][] land) {
        int answer = 0;
        R = land.length;
        C = land[0].length;
        visited = new boolean[R][C];
        ans_arr = new int[C];
        for(int i=0;i<R;i++) {
            for(int j=0;j<C;j++) {
                if(visited[i][j]) continue;
                if(land[i][j] != 1) continue;
                BFS(land, i, j);
            }
        }
        for(int i=0;i<C;i++) {
            if(answer < ans_arr[i]) answer = ans_arr[i];
        }
        return answer;
    }
    
    private void BFS(int[][] land, int r, int c) {
        Set<Integer> col_set = new HashSet<>();
        Queue<int[]> queue = new ArrayDeque<>();
        int area_size = 0;
        queue.add(new int[]{r, c});
        visited[r][c] = true;
        while(!queue.isEmpty()) {
            int[] current = queue.poll();
            area_size++;
            int x = current[0];
            int y = current[1];
            col_set.add(y);
            for(int i=0;i<4;i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];
                if(nx < 0 || nx >= R || ny < 0 || ny >= C) continue;
                if(visited[nx][ny]) continue;
                if(land[nx][ny] != 1) continue;
                queue.add(new int[]{nx, ny});
                visited[nx][ny] = true;
            }
        }
        for(Integer i : col_set) {
            ans_arr[i] += area_size;
        }
    }
}