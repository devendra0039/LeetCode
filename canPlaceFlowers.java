class SolutionCPF {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        boolean res = false;
        if (flowerbed.length > 2) {
            for (int i = 0; i < flowerbed.length; i++) {
                if (i == 0 || i == flowerbed.length - 1) {
                    if(i == 0 && flowerbed[i] == 0 && flowerbed[i + 1] == 0){
                        if (n == 0) {
                            res = true;
                            break;
                        } else {
                            flowerbed[i] = 1;
                            n = n - 1;
                        }
                    } else if (i == flowerbed.length - 1 && flowerbed[i] == 0 && flowerbed[i - 1] == 0) {
                        if (n == 0) {
                            res = true;
                            break;
                        } else {
                            flowerbed[i] = 1;
                            n = n - 1;
                        }
                    }
                } else if (flowerbed[i] == 0 && flowerbed[i + 1] == 0 && flowerbed[i - 1] == 0) {
                    if (n == 0) {
                        res = true;
                        break;
                    } else {
                        flowerbed[i] = 1;
                        n = n - 1;
                    }
                }
            }
        } else {
            for (int i = 0; i < flowerbed.length; i++) {
                if (flowerbed.length == 1) {
                    if (flowerbed[0] == 0) {
                        if (n == 0) {
                            res = true;
                        } else {
                            flowerbed[i] = 1;
                            n = n - 1;
                        }
                    }
                } else if (flowerbed.length == 2) {
                    if (flowerbed[0] == 0 && flowerbed[1] == 0) {
                        if (n == 0) {
                            res = true;
                        } else {
                            flowerbed[i] = 1;
                            n = n - 1;
                        }
                    }
                }
            }
        }
        if (n == 0) {
            res = true;
        }
        return res;
    }
}

public class canPlaceFlowers {
    public static void main(String[] args) {
        SolutionCPF sol = new SolutionCPF();
        int[] flowerbed = {0,1,0};
        int n = 1;
        System.out.println(sol.canPlaceFlowers(flowerbed, n));

    }
}
