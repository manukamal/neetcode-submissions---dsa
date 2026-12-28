class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        List<String> stack = new ArrayList<>();

        backtrack(0,0,n,stack,result);
        return result;
    }
    public static void backtrack(int openN,int closeN,int n,List<String> stack,List<String> result){
        if(openN==closeN && closeN==n){
            result.add(String.join("",stack));
            return;
        }
        if(openN<n){
            stack.add("(");
            backtrack(openN+1,closeN,n,stack,result);
            stack.remove(stack.size()-1);
        }
        if(closeN<openN){
            stack.add(")");
            backtrack(openN,closeN+1,n,stack,result);
            stack.remove(stack.size()-1);
        }
    }
}
