class TRWSolution {
    int calculateWaterTrape(int[] height, int l, int r, int waterTrapped, int minVal){
        for(int i=l+1;i<r;i++){
            waterTrapped+=minVal-height[i];
        }
        return waterTrapped;
    }
    public int trap(int[] height) {
        int waterTrapped = 0;
        int n = height.length;
        if (n<3)
            return waterTrapped;
        int i=0;
        boolean isIteratedTillLast=false;
        while (i<n-1){
            if(isIteratedTillLast==false){
                int j=i+1;
                while (j<n){
                    if(height[j]>=height[i]){
                        if(i+1 != j){
                            waterTrapped=calculateWaterTrape(height,i,j,waterTrapped,height[i]);
                        }
                        i=j;
                        break;
                    }else {
                        j++;
                        if(j==n-1){
                            isIteratedTillLast=true;
                        }
                    }
                }
            }else {
                int j=n-1;
                int lastBigestValueIndex= j;
                while (j>i && i<lastBigestValueIndex){
                    if(height[lastBigestValueIndex]<height[j]){
                        lastBigestValueIndex=j;

                    }
                    j--;
                    if(j==i){
                        waterTrapped=calculateWaterTrape(height,i,lastBigestValueIndex,waterTrapped,height[lastBigestValueIndex]);
                        i=lastBigestValueIndex;
                        j=n-1;
                    }
                }
            }
        }

       return waterTrapped;
    }
}

public class TrappingRainWater {
    public static void main(String[] args) {
        TRWSolution sol = new TRWSolution();
        int[] height = {0,1,0,2,1,0,1,4,2,1,2,3,1};
        System.out.println(sol.trap(height));
    }
}
