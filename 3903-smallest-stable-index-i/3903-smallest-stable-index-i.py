
class Solution:
    def firstStableIndex(self, nums: list[int], k: int) -> int:
        for i in range(len(nums)):
            num1 = max(nums[:i+1])
            num2 = min(nums[i:])

            if num1 - num2 <= k:
                return i

        return -1
