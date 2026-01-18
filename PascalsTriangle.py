numRows = 5
arr=[]
for i in range(1,numRows+1):
    newArr=[]
    for j in range(1,i+1):
        if j==1:
            newArr.append(1)
        elif(i==j):
            newArr.append(1)
        else:
            preArr=arr[i-2]
            newArr.append(preArr[j-1]+preArr[j-2])
    arr.append(newArr)
print(arr)