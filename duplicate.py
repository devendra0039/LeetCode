nums=[1,2,3,4,1]
arr=set()
for ele in nums:
    if ele in arr:
        print(True)
    arr.add(ele)
print(False)