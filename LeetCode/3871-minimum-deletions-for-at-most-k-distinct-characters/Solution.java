class Solution {
    public int minDeletion(String s, int k) {
        int a[] = new int[26];
        for(int i =0;i<s.length();i++){
            a[s.charAt(i)-'a']++;
        }
        Arrays.sort(a);
        int sum =0;
        for(int i=0;i<26-k;i++){
            sum+=a[i];
        }
        return sum;
    }
}