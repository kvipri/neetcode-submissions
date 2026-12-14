class Node{
    private Node[] links = new Node[26] ;
    private boolean flag = false;

    void put(char ch , Node node){
        links[ch - 'a'] = node;
    }

    boolean containsKey(char ch){
        return links[ch - 'a'] != null ;
    }

    Node get(char ch){
        return links[ch - 'a'] ;
    }

    void setEnd(){
        flag = true ;
    }

    boolean isEnd(){
        return flag ;
    }
}

class WordDictionary {
    private Node root ;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node node = root;
        for(char ch : word.toCharArray()){
            if(!node.containsKey(ch)){
                node.put(ch , new Node());
            }
            node = node.get(ch);
        }
        node.setEnd();
    }

    public boolean search(String word) {
        return helper( word , 0 , root);
    }

    private boolean helper(String word, int i , Node node){
        if( i == word.length()){
            return node.isEnd();
        }

        char ch = word.charAt(i);

        if( ch =='.'){
            for( char c = 'a' ; c <= 'z'; c++){
                if(node.containsKey(c)){
                    if(helper( word , i + 1 , node.get(c))){
                        return true;
                    }
                }
            }
            return false;
        }

        if(!node.containsKey(ch)){
            return false;
        }

        return helper(word , i + 1 , node.get(ch));
        
    }
}
