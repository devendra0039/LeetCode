nums = [1,7,3,6,5,6]
totalSum = 0
leftSum = 0
ans = -1
for ele in nums:
    totalSum += ele
for i in range(len(nums)):
    totalSum-=nums[i]
    if totalSum == leftSum:
        ans=i
    leftSum+=nums[i]
print(ans)