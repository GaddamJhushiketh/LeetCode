class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int t = 0;
        while(true){
            int ch = numChildren+1;
            int child = Math.min(8,numChildren+1);
            int adult = Math.min(4,numAdults);
            int extra = 12-child-adult;
            child+=Math.min(ch-child,extra);
            extra = 12-child-adult;
            adult+=Math.min(numAdults-adult,extra);
            if(child>numChildren){
                return t;
            }
            numChildren -= child;
            numAdults-=adult;
            t+=5;
        }
    }
}