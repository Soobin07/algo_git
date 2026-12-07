class Solution {
    public long solution(long n) {
        long answer = -1;
        long sq = 1;
        while(sq * sq <= n){
            if(sq * sq == n){
                answer = 0;
                break;
            }
            sq++;
        }
        if(answer == 0){
            sq += 1;
            answer = sq * sq;
        }
        
        return answer;
    }
}
