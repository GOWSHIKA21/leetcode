class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int s:stones){
            pq.offer(s);
        }
        while(pq.size()>1){
            int f=pq.poll();
            int s=pq.poll();
            if(f!=s){
                pq.offer(f-s);
            }
            
        }
        return pq.isEmpty()?0:pq.poll();
    }
}