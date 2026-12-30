class Solution {
    public int numberOfRounds(String loginTime, String logoutTime) {

        String[] a = loginTime.split(":");
        String[] b = logoutTime.split(":");

        int st = Integer.parseInt(a[0])*60
               + Integer.parseInt(a[1]);

        int en = Integer.parseInt(b[0])*60
               + Integer.parseInt(b[1]);

        if(en < st) {
            en += 1440;
        }

        while(st % 15 != 0) {
            st++;
        }

        while(en % 15 != 0) {
            en--;
        }

        return Math.max(0, (en-st)/15);
    }
}