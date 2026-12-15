class Solution {
    public String solution(String my_string, int s, int e) {
        StringBuffer answer = new StringBuffer();
        // before reverse
        for(int i = 0 ; i < s ; i++){
            answer.append(my_string.charAt(i));
        }
        // reverse
        for(int i = 0 ; i <= e - s ; i++){
            answer.append(my_string.charAt(e-i));
        }
        // after
        for(int i = e+1 ; i < my_string.length() ; i++){
            answer.append(my_string.charAt(i));
        }
        
        return answer.toString();
    }
}
