class Solution:
    def partition(self, s: str) -> List[List[str]]:
        result = []
        path = []

        def backtrack(start):
            if (start==len(s)):
                result.append(path[:])
                return

            for end in range(start+1,len(s)+1):
                peice = s[start:end]
                if(peice==peice[::-1]):
                    path.append(peice)
                    backtrack(end)
                    path.pop()
        backtrack(0)
        return result

    
        