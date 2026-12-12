class Solution {
    public int solution(String myString, String pat) {
        int answer = 0;
        for(int i = 0 ; i < myString.length() - pat.length() + 1; i++){
            boolean isIt = true;
            for(int j = 0 ; j < pat.length() ; j++){
                if(myString.charAt(i+j) != pat.charAt(j)){
                    isIt = false;
                    break;
                }
            }
            if(isIt){
                answer++;
            }
        }
        return answer;
    }
}
