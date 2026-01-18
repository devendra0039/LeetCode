arr=[1,1,1,2]
n=len(arr)
newArr=[1]
uniqvalue=set()
if(n==1):
    print(newArr)
uniqvalue.add(arr[0])
for i in range(1,n):
    uniqvalue.add(arr[i])
    newArr.append(len(uniqvalue))
print(newArr)
print(2/100)
    