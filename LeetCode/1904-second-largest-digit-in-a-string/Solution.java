class Solution {
    public int secondHighest(String s) {
        int f =-1;
        int se =-1;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int n = c-'0';
                if(f<n){
                    se =f;
                    f =n;
                }
                else if(f>n && se<n){
                    se = n;
                }
            }
        }
        return se;
    }
}