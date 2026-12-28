class Solution {
    public boolean canBeValid(String s, String locked) {
        int n = s.length();

        if (n % 2 != 0)
            return false;

        int count = 0;

        // Left to right
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(' || locked.charAt(i) == '0')
                count++;
            else
                count--;

            if (count < 0)
                return false;
        }

        count = 0;

        // Right to left
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == ')' || locked.charAt(i) == '0')
                count++;
            else
                count--;

            if (count < 0)
                return false;
        }

        return true;
    }
}