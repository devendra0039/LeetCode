strs = ["eat","tea","tan","ate","nat","bat"]

Dict = {}
if(len(strs)==1):
    print([strs])

else:
    for ele in strs:
        charArr = [*ele]
        charArr.sort()
        sortedStr=""
        for i in charArr:
            sortedStr+i
        if(sortedStr in Dict.keys()):
            Dict[sortedStr].append(ele)
        else:
            Dict[sortedStr]=[ele]
print(Dict)

    