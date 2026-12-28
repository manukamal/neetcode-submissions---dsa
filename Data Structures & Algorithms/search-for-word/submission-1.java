class Solution {

    static Set<String> path = new HashSet<>();

    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for(int r=0;r<=rows;r++){
            for(int c=0;c<cols;c++){
                if(dfs(board,word,r,c,0)){
                    path.clear();
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean dfs(char[][] board,String word,int r,int c,int i){
        if(i==word.length()){
            return true;
        }
        String cell = r+","+c;
        if(
            r<0 || r>=board.length ||
            c<0 || c>=board[0].length ||
            board[r][c] != word.charAt(i) ||
            path.contains(cell)
        ){
            return false;
        }
        path.add(cell);
        boolean found = dfs(board,word,r+1,c,i+1) ||
                        dfs(board,word,r-1,c,i+1) ||
                        dfs(board,word,r,c+1,i+1) ||
                        dfs(board,word,r,c-1,i+1);
        path.remove(cell);
        return found;
    }
}
