class Solution {
    public int maxVowels(String s, int k) {
        int windowVowels = 0;
        int maxVowels = 0;

        // Count vowels in the first window
        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                windowVowels++;
            }
        }

        maxVowels = windowVowels;

        // Slide the window
        for (int i = k; i < s.length(); i++) {

            // Remove the outgoing character
            if (isVowel(s.charAt(i - k))) {
                windowVowels--;
            }

            // Add the incoming character
            if (isVowel(s.charAt(i))) {
                windowVowels++;
            }

            maxVowels = Math.max(maxVowels, windowVowels);
        }

        return maxVowels;
    }

    private boolean isVowel(char ch) {
        return "aeiou".indexOf(ch) != -1;
    }
}