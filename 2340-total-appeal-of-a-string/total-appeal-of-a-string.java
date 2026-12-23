class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last,-1);
        long total =0;
        for(int i=0;i<n;i++){
            int c = s.charAt(i)-'a';
            long left = i-last[c];
            long right = n-i;
            total += left * right;
            last[c] = i;
        }
        return total;
    }
}