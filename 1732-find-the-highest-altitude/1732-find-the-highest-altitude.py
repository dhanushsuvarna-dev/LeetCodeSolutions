class Solution:
    def largestAltitude(self, gain: list[int]) -> int:
        num = [0]
        for i in range(len(gain)):
            num.append(num[i] + gain[i])
        num1 = max(num)
        return num1