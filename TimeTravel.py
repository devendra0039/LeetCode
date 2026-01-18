arr=[2024,2022,2023]
n=len(arr)
a=0
for i in range(n-1):
    if(arr[i]>arr[i+1]):
        a+=2
    else:
        a+=1
print(a)