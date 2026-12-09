class Solution {
    public boolean isPalindrome(String s) {
        String str = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        StringBuilder strRev = new StringBuilder(str);
        strRev.reverse();
        if (str.equals(strRev.toString())) {
            return true;
        }
        return false;
    }
}