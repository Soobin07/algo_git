class Solution {
    public String solution(int age) {
        String answer = "";
        String age_s = ""+age;
        for(int i = 0 ; i < age_s.length() ; i++){
            answer += (char)('a' - '0' + age_s.charAt(i));
        }
        return answer;
    }
}
