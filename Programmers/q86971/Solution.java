package Programmers.q86971;

import java.util.*;

class Solution {
    public int solution(int n, int[][] wires) {
        int answer = 10000000;
        
        List<List<Integer>> edgelist = new ArrayList<>();
        for(int i=0;i<=n;i++) edgelist.add(new ArrayList<>());
        for(int i=0;i<wires.length;i++) {
            edgelist.get(wires[i][0]).add(wires[i][1]);
            edgelist.get(wires[i][1]).add(wires[i][0]);
        }
        for(int i=0;i<wires.length;i++) {
            edgelist.get(wires[i][0]).remove((Integer)wires[i][1]);
            edgelist.get(wires[i][1]).remove((Integer)wires[i][0]);
            List<Integer> temp = BFS(n, edgelist);
            int compare = temp.get(0) - temp.get(1);
            if(compare < 0) compare *= (-1);
            if(answer > compare) answer = compare;
            edgelist.get(wires[i][0]).add(wires[i][1]);
            edgelist.get(wires[i][1]).add(wires[i][0]);
        }
        return answer;
    }
    
    private List<Integer> BFS(int n, List<List<Integer>> edgelist) {
        boolean[] visited = new boolean[n+1];
        List<Integer> result = new ArrayList<>();
        for(int i=1;i<=n;i++) {
            if(visited[i]) continue;
            int nodes = 0;
            Queue<Integer> queue = new ArrayDeque<>();
            queue.add(i);
            visited[i] = true;
            while(!queue.isEmpty()) {
                int cur = queue.poll();
                nodes++;
                for(int node : edgelist.get(cur)) {
                    if(!visited[node]) {
                        queue.add(node);
                        visited[node] = true;
                    }
                }
            }
            result.add(nodes);
        }
        return result;
    }
}
