public class SeprateStone {
    public static void main(String[] args) {
        int n=5;
        int k=2;
        int w=0;
        int b=0;
        int[] arr = {1,1,1,1,1};
        for(int i=0; i<n;i++){
            if(arr[i]==1){
                w++;
            }else {
                b++;
            }
        }
        double wCount = (double) w/k;
        int wbag= (int)Math.ceil(wCount);
        double bCount = b/k;
        int bBag = (int)Math.ceil(bCount);
        System.out.println(wbag+bBag);

    }
}
