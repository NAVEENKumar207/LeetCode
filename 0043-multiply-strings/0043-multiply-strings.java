class Solution {
    public String multiply(String num1, String num2) {
        int n1 = 0;
        int[] digits = new int[num1.length() + num2.length()];

        for (int i = num1.length() - 1; i >= 0; i--) {
            for (int j = num2.length() - 1; j >= 0; j--) {
                int product = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int position = i + j + 1;

                product = product + digits[position];
                digits[position] = product % 10;
                digits[position - 1] = digits[position - 1] + product / 10;
            }
        }

        String result = "";
        boolean started = false;

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] != 0) {
                started = true;
            }
            if (started) {
                result = result + (char) ('0' + digits[i]);
            }
        }

        if (!started) {
            result = "0";
        }
        return result;
    }
}