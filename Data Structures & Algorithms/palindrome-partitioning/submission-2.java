class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrack(s,0,new ArrayList<>(),result);
        return result;
    }

    public static void backtrack(String s,int start, List<String> path,List<List<String>> result){
        if(start==s.length()){
            result.add(new ArrayList<>(path));
            return;
        }

        for(int end = start+1;end<=s.length();end++){
            String peice = s.substring(start,end);

            if(is_pallindrome(peice)){
                path.add(peice);
                backtrack(s,end,path,result);
                path.remove(path.size()-1);
            }
        }
    }

    public static boolean is_pallindrome(String p){
        int left =0,right = p.length()-1;
        while (left<right){
            if(p.charAt(left)!=p.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
