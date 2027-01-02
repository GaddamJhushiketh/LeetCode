class Solution {
    public static final long MOD = 1_000_000_007L;
    public int maximumPowerValue(int n) {
        if(n == 1){
            return 1;
        }
        int x = 1;
        int y = n-1;
        double max = y*Math.log(x);
        for(int i=2;i<=n;i++){
            int j = n-i;
            double curr = j*Math.log(i);
            if(curr>max){
                max = curr;
                x =i;
                y =j;
            }
        }
        return modPower(x,y,MOD);
    }
    public int modPower(long x, long y, long m){
        long ans = 1;
        x%=m;
        while(y>0){
            if((y & 1) == 1){
                ans = (ans*x)%m;
            }
            x = (x*x)%m;
            y>>=1;
        }
        return (int)ans;
    }
}