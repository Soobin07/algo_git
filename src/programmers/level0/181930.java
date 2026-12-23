class Solution {
    public int solution(int a, int b, int c) {
        int answer = 0;
        int sameNum = 0;
        if(a == b){
            sameNum++;
        }
        if(b == c){
            sameNum++;
        }
        if(c == a){
            sameNum++;
        }
        
        answer = a + b + c;
        if(sameNum >= 1){
            answer *= (a * a + b * b + c * c);
        }
        if(sameNum >= 3){
            answer *= (a * a * a + b * b * b + c * c * c);
        }
        
        return answer;
    }
}
