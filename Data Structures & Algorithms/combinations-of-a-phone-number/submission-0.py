class Solution:
    def letterCombinations(self, digits: str) -> List[str]:
        phone = {
            "2":"abc",
            "3":"def",
            "4":"ghi",
            "5":"jkl",
            "6":"mno",
            "7":"pqrs",
            "8":"tuv",
            "9":"wxyz"
        }

        if not digits:
            return []
        
        result = []
        path = []

        def backtrack(i):
            if (i==len(digits)):
                result.append("".join(path))
                return
            for letter in phone[digits[i]]:
                path.append(letter)
                backtrack(i+1)
                path.pop()
        backtrack(0)
        return result
        