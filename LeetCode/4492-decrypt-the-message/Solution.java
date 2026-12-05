class Solution {
    public String decryptMessage(String s) {
        String temp = s;
        String[] ws = temp.split("\\s+");
        StringBuilder ans = new StringBuilder();
        for(String w : ws){
            int i = w.lastIndexOf('#');
            String str = w.substring(0,i);
            int key = Integer.parseInt(w.substring(i+1));
            for(char ch : str.toCharArray()){
                ans.append((char)('a'+(ch-'a'-key%26+26)%26));
            }
            ans.append(" ");
        }
        return ans.toString().trim();
    }
}