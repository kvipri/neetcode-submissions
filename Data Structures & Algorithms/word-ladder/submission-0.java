class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>(wordList);

        if(!set.contains(endWord)){
            return 0;
        }

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        set.remove(beginWord);

        return bfs(q ,set , endWord , 1) ;
    }

    int bfs(Queue<String>q, Set<String>set , String endWord , int level){
        if(q.isEmpty()){
            return 0;
        }

        int size = q.size();

        for(int i =0 ;i < size;i ++){
            String word= q.poll();

            if(word.equals(endWord)){
                return level;
            }


            StringBuilder sb = new StringBuilder(word);

            for (int j = 0; j < sb.length(); j++) {
                char currentchar = sb.charAt(j);
             for(char c = 'a' ; c <= 'z' ; c ++){
                if( currentchar == c){
                    continue ;
                }
                //try possible chars
               sb.setCharAt(j , c);
               String next = sb.toString();

               if(set.contains(next)){
                //if contains add to q and remove from set
                q.offer(next);
                set.remove(next);
               }
             }
             //add back the original char
             sb.setCharAt(j,currentchar );
           }
        
        }

        return bfs(q, set, endWord, level + 1);
    }
}
