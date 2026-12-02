class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord)) return 0;
        Map<String, List<String>> map = new HashMap<>();
        wordList.add(beginWord);
        for(String word: wordList) {
            for(int i=0; i < word.length(); i++) {
                String key = word.substring(0, i) + "*" + (word.substring(i+1));
                map.computeIfAbsent(key, k->new ArrayList<>()).add(word);
            }
        }

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        q.offer(beginWord);
        visited.add(beginWord);
        int res = 1;
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i < size; i++) {
                String cur = q.poll();
                if(cur.equals(endWord)) return res;
                for(int j=0; j < cur.length(); j++) {
                    String key = cur.substring(0, j) + "*" + cur.substring(j+1);
                    for(String nei: map.get(key)) {
                        if(!visited.contains(nei)) {
                            q.offer(nei);
                            visited.add(nei);
                        }
                    }
                }
            }
            res++;
        }

        return 0;

    }
}
