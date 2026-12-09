import java.util.*;

    class Solution {
        public int[] solution(int[] progresses, int[] speeds) {
            
            Deque<Integer> q = new ArrayDeque<>();
            for (int i = 0; i < progresses.length; i++) {
                int days = (100 - progresses[i] + speeds[i] - 1) / speeds[i];
                q.offer(days);
            } 

            
            List<Integer> result = new ArrayList<>();
            while (!q.isEmpty()) {
                int first = q.poll();
                int count = 1;
                while (!q.isEmpty() && q.peek() <= first) {
                    q.poll();
                    count++;
                }
                result.add(count); 
            } 

            
            int[] answer = new int[result.size()];
            for (int i = 0; i < result.size(); i++) {
                answer[i] = result.get(i);
            }

            return answer;
        }
    }