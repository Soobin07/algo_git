class Solution {
    public int solution(int i, int j, int k) {
        int answer = 0;
        for(int l = i ; l <= j ; l++){
            String tmp = ""+l;
            for(int m = 0 ; m < tmp.length() ; m++){
                if((tmp.charAt(m) - '0') == k){
                    answer++;
                }
            }
        }
        return answer;
    }
}
