class Solution {
    public String categorizeBox(int length, int width, int height, int mass) {
        long volume = (long) length * width * height;
        boolean bulky = volume >= 1000000000 || length >= 10000 || width >= 10000 ||height >= 10000;
        boolean heavy = mass >= 100;
        String str = "";
        if (bulky && heavy) {
            str = "Both";
        }
        else if (bulky && !heavy) {
            str = "Bulky";
        }
        else if (heavy && !bulky) {
            str = "Heavy";
        }
        else {
            str = "Neither";
        }

        return str;
    }
}
