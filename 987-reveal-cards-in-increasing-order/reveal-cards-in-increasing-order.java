class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {

        int n = deck.length;

        Arrays.sort(deck);

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            q.offer(i);
        }

        int[] ans = new int[n];

        for (int x : deck) {

            ans[q.poll()] = x;

            if (!q.isEmpty()) {
                q.offer(q.poll());
            }
        }

        return ans;
    }
}