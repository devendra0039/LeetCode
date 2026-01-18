import math
n=5
initial_price = 88
percenatage_change = [2,5,-3,-3,8]
arr=[]
max_p=0
for i in range(n):
        new=initial_price+((percenatage_change[i]/100)*initial_price)
        initial_price=math.floor(new)
        arr.append(initial_price)
n=len(arr)
for i in range(n):
    for j in range(i+1,n):
        if(arr[j]-arr[i] > max_p):
            max_p=arr[j]-arr[i]
        
print(arr)
print(max_p)