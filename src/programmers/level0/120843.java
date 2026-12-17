class Solution {
    public int solution(int[] numbers, int k) {
        int answer = 0;
        for(int i = 0 ; i < k - 1; i++){
            answer += 2;
            answer %= numbers.length;
            System.out.println(answer);
        }
        return numbers[answer];
    }
}
