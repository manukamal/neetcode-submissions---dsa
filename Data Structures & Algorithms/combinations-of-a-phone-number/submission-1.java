class Solution {
    
    static Map<Character,String> phone = Map.of(
        '2',"abc",
        '3',"def",
        '4',"ghi",
        '5',"jkl",
        '6',"mno",
        '7',"pqrs",
        '8',"tuv",
        '9',"wxyz"
    );
    
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.isEmpty()){
            return result;
        }

        backtrack(0,digits, new StringBuilder(),result);
        return result;
    }

    public static void backtrack(int i, String digits,StringBuilder path,List<String> result){
        if(i==digits.length()){
            result.add(path.toString());
            return;
        }
        for(char letter:phone.get(digits.charAt(i)).toCharArray()){
            path.append(letter);
            backtrack(i+1,digits,path,result);
            path.deleteCharAt(path.length()-1);
        }
    }
}
