class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:

        anagram_map = {}
        res = []

        for word in strs:
            s = "".join(sorted(word))
            anagram_map.setdefault(s,[]).append(word)
        
        for key,val in anagram_map.items():
            res.append(val)
        return res

        