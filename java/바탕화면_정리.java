import java.util.*;

/**
 * https://school.programmers.co.kr/learn/courses/30/lessons/161990?language=java
 */
class Solution {
    public int[] solution(String[] wallpaper) {
        int[] answer = new int[4];
        
        int lux = wallpaper.length;       // 최소 행
        int luy = wallpaper[0].length();  // 최소 열
        int rdx = 0;                      // 최대 행 + 1
        int rdy = 0;                      // 최대 열 + 1
        
        for(int i =0; i < wallpaper.length; i++){
            String item = wallpaper[i];
            int first = item.indexOf('#');
            int last = item.lastIndexOf('#');
            
            if(first == -1) continue;
        
            lux = Math.min(lux, i);
            luy = Math.min(luy, first);
            rdx = Math.max(rdx, i + 1);
            rdy = Math.max(rdy, last + 1);
        }
        
        answer[0] = lux;
        answer[1] = luy;
        answer[2] = rdx;
        answer[3] = rdy;
        
        return answer;
    }
}