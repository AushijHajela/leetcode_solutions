class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map=new HashMap<>();

        for(String st:words)
        {
            map.put(st,map.getOrDefault(st,0)+1);
        }

        PriorityQueue<String> pq=new PriorityQueue<>(
            (a,b)-> {
                if (map.get(a).equals(map.get(b))) {
                    return b.compareTo(a);
                }
                return Integer.compare(map.get(a), map.get(b));
            }
        );

        for(String st:map.keySet())
        {
            pq.offer(st);

            if(pq.size()>k)
            {
                pq.poll();
            }
        }
        List<String> ans = new ArrayList<>();

        while (!pq.isEmpty()) {
            ans.add(pq.poll());
        }

        Collections.reverse(ans);

        return ans;
        
    }
}