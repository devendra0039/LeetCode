class MWCSolution{
    public int maxArea(int[] height) {
        int max= 0;
        int i=0;
        int n= height.length-1;
        int j=n;
        while (i<n && i!=j){
            if(height[i]<=height[j]){
                int water=height[i]*(j-i);
                if(water>max){
                    max=water;
                }
                i++;
                j=n;
            }else {
                int water = height[j]*(j-i);
                if(water>max){
                    max=water;
                }
                j--;
            }
        }
        return max;
    }
}
public class MostWaterContainer {
    public static void main(String[] args) {
        MWCSolution sol = new MWCSolution();
        int[] height = {1,1};
        System.out.println(sol.maxArea(height));
    }
}
