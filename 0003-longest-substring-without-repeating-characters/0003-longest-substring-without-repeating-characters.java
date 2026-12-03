class Solution {
    public int lengthOfLongestSubstring(String s) {

        if (s.length() == 0) {
            return 0;
        }

        String[] substrings = new String[s.length()];
        int count = 0;

        String current = "";

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Check whether character already exists
            if (current.indexOf(ch) == -1) {

                // Character is unique
                current = current + ch;

            } else {

                // Duplicate found
                substrings[count] = current;
                count++;

                // Find position of duplicate character
                int position = current.indexOf(ch);

                // Keep characters after the duplicate
                current = current.substring(position + 1) + ch;
            }
        }

        // Store the last substring
        if (current.length() > 0) {
            substrings[count] = current;
            count++;
        }

        // Find the longest substring
        int maxLength = 0;

        for (int i = 0; i < count; i++) {

            if (substrings[i].length() > maxLength) {
                maxLength = substrings[i].length();
            }
        }

        return maxLength;
    }
}