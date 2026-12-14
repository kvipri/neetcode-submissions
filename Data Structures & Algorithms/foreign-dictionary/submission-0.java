class Solution {
    public String foreignDictionary(String[] words) {
      Map<Character, List<Character>> adj = new HashMap<>();
      Map<Character , Integer> indegree = new HashMap<>();
      Queue<Integer> queue = new LinkedList<>();
      StringBuilder sb = new StringBuilder();

      for(String word : words){
        for(char ch: word.toCharArray()){
            adj.putIfAbsent(ch ,new ArrayList<>());
            indegree.putIfAbsent(ch , 0);
        }
      }

      for(int i = 0 ; i < words.length - 1 ; i ++){
        String w1 = words[i];
        String w2 = words[i + 1];

        int len = Math.min(w1.length() , w2.length());

        boolean found = false ;

        for(int j = 0 ; j < len ; j ++){
            char ch1 = w1.charAt(j) ;
            char ch2 = w2.charAt(j) ;

            if(ch1!= ch2){
                if(!adj.get(ch1).contains(ch2)){
                    adj.get(ch1).add(ch2);
                    indegree.put(ch2 , indegree.get(ch2) + 1);
                }

                found = true ;
                break;
            }
        }
        if(!found && w1.length() > w2.length()) return "";
      }

      Queue<Character> q  = new LinkedList<>();

      for(char ch : indegree.keySet()){
        if(indegree.get(ch) == 0){
            q.offer(ch);
        }
      }
      StringBuilder res = new StringBuilder();

        while(!q.isEmpty()) {

            char curr = q.poll();
            res.append(curr);

            for(char next : adj.get(curr)) {

                indegree.put(next, indegree.get(next) - 1);

                if(indegree.get(next) == 0) {
                    q.offer(next);
                }
            }
        }

        // Cycle detection
        if(res.length() != indegree.size()) {
            return "";
        }

        return res.toString();
    }
}
