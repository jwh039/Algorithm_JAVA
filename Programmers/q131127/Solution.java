package Programmers.q131127;

// 할인 행사

import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        int answer = 0;
        
        int SUM = 0;
        
        Map<String, Integer> wantmap = new HashMap<>();
        Map<String, Integer> current = new HashMap<>();
        
        for(int i=0;i<want.length;i++) {
            wantmap.put(want[i], number[i]);
            SUM += number[i];
        }
        for(int i=0;i<discount.length;i++) {
            int removeindex = i-SUM;
            Integer temp = current.get(discount[i]);
            if(temp == null) {
                current.put(discount[i], 1);
            } else {
                current.put(discount[i], temp+1);
            }
            if(removeindex >= 0) {
                temp = current.get(discount[removeindex]);
                if(temp <= 1) {
                    current.remove(discount[removeindex]);
                } else {
                    current.put(discount[removeindex], temp-1);
                }
            }
            if(current.equals(wantmap)) answer++;
        }
        return answer;
    }
}
