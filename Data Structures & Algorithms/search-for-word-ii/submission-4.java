class Solution {
    class Node{
    private Node[] links = new Node[26] ;
    private  String word = null ;
    }

    private Node root ;
    private List<String> res;

    public List<String> findWords(char[][] board, String[] words) {
        root = new Node();
        res = new ArrayList<>();

        for(String word : words){
            Node node = root;

            for(char ch : word.toCharArray()){
                if(node.links[ch - 'a'] == null){
                    node.links[ch - 'a'] = new Node();
                }

                node = node.links[ch - 'a'] ;
            }
            node.word = word;
        }


        for(int i = 0 ; i< board.length; i++){
            for(int j = 0; j < board[0].length ;j ++){
                dfs(board , i , j , root) ;
            }
        }
        return res ;
    }

    private void dfs(char[][] board , int i , int j , Node node){
        if (i < 0 || j < 0 ||
            i >= board.length || j >= board[0].length) {
            return;
        }

        char ch = board[i][j];

        if(ch == '.' || node.links[ch-'a'] ==  null){
            return ;
        }

        node = node.links[ch-'a'];

        if(node.word!= null){
            res.add(node.word);
            node.word = null ;
        }

        board[i][j] ='.' ;

        dfs(board, i + 1 , j , node) ;
        dfs(board, i -1, j , node) ;
        dfs(board, i, j - 1, node) ;
        dfs(board, i, j + 1 , node) ;

        board[i][j] = ch ;
    } 
}
