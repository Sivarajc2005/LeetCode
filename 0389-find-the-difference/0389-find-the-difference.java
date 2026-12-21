class Solution {
    public char findTheDifference(String s, String t) {
        char ch = t.charAt(0);
        for(int i = 0; i < s.length(); i++) {
            ch ^= s.charAt(i);
        }
        for(int i = 1; i < t.length(); i++) {
            ch ^= t.charAt(i);
        }
        return ch;
    }
}