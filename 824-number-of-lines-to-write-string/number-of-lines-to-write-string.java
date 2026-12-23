class Solution {
    public int[] numberOfLines(int[] widths, String s) {

        int lines = 1, sum = 0;

        for (int i = 0; i < s.length(); i++) {

            int w = widths[s.charAt(i) - 'a'];

            if (sum + w > 100) {
                lines++;
                sum = w;
            } 
            else {
                sum += w;
            }
        }

        return new int[]{lines, sum};
    }
}