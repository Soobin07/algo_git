class Solution {
    public int solution(int[] array) {
        int answer = 0;
        for(int i : array){
            String str = ""+i;
            char[] str_char = str.toCharArray();
            for(char j : str_char){
                if(j == '7'){
                    answer++;
                }
            }
        }
        return answer;
    }
}
