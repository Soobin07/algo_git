class Solution {
    public boolean solution(int x) {
        boolean answer = true;
        int sum = 0;
        String X = ""+x;
        for(int i = 0 ; i < X.length() ; i++){
            sum += (X.charAt(i)-'0');
        }
        answer = x%sum == 0? true:false;
        return answer;
    }
}
