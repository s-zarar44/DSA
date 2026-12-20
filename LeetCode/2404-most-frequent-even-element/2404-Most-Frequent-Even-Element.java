class Solution {
    public int mostFrequentEven(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            if (num % 2 == 0) {
                if (map.containsKey(num)) map.put(num, map.get(num)+1);
                else map.put(num, 1); 
            }
        }
        int max = 0;
        
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            max = Math.max(max, entry.getValue());
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == max) pq.offer(entry.getKey());
        }
        return pq.isEmpty() ? -1 : pq.peek();
    }
}