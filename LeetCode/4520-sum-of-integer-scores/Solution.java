class Solution {
    public int scoresSum(int[] nums) {
        int sum =0;
        for(int n : nums){
            int[] freq = new int[10];
            int temp = n;
            while(temp>0){
                freq[temp%10]++;
                temp/=10;
            }
            for(int i=0;i<10;i++){
                if(freq[i]>=2){
                    sum+=i*freq[i];
                }
            }
        }
        return sum;
    }
}