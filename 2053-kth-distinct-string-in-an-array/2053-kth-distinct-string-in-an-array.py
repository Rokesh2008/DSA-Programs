class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        amt = k
        char = ""
        for i in range(len(arr)):
            if arr.count(arr[i])==1:
                amt-=1
                if(amt == 0):
                    return arr[i]
        return ""      
