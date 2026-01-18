arr=[[1,2,9],[5,4,7],[8,3,6]]
newArr=[]
finalEle=''
for i in range (len(arr)):
    arr[i].sort(reverse=True)
    newEle=''
    for ele in arr[i]:
        newEle+=str(ele)
    newArr.append(int(newEle))
print(newArr)
newArr.sort(reverse=True)
for ele in newArr:
    finalEle+=str(ele)

print(finalEle)

