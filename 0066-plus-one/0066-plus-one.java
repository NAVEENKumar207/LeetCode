class Solution {
    public int[] plusOne(int[] digits) {
        int remainder = 1;
        for(int i = digits.length-1; i >= 0; i--) {
            int sum = digits[i] + remainder;
            digits[i] = sum % 10;
            remainder = sum / 10;
        }
        if(remainder != 0) {
            int[] result = new int[digits.length+1];
            result[0] = remainder;
            for(int i = 0; i < digits.length; i++) {
                result[i+1] = digits[i];
            }
            digits = result;
        }
        return digits;
    }
}