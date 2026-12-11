class Solution {
    public long solution(long n) {
        long answer = 0;
        int[] cnt = new int[10];
        String n_str = ""+n;
        for(int i = 0 ; i < n_str.length() ; i++){
            cnt[n_str.charAt(i)-'0']++;
        }
        int idx = 9;
        for(int i = 0 ; i < n_str.length() ; i++){
            if(cnt[idx]==0){
                i--;
                idx--;
            }else{
                cnt[idx]--;
                answer*=10;
                answer+=idx;
            }
        }
        return answer;
    }
}
