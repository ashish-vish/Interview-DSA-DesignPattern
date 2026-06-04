package arrays;

public class TrappingRainWater {
    static void main() {
        int[] a = {1,2,0,3,1,2,0,4,2,3};
        int length = a.length;
        int[] leftMax = new int[length];
        int[] rightMax = new int[length];
        int[] result = new int[length];

        leftMax[0]=0;
        rightMax[length-1]=0;

        int max=a[0];
        for (int i=1;i<length;i++){
            if (max < a[i-1])
                max=a[i-1];
            leftMax[i]=max;
        }
//        int[] a = {1,2,0,3,1,2,0,4,2,3};
        max = a[length-1];
        for (int i=length-2; i>=0; i--){
            if (max < a[i+1])
                max = a[i+1];
            rightMax[i] = max;
        }
        int res =0;
        for (int i =0 ;i<length-1; i++){
            res += Math.max(Math.min(leftMax[i], rightMax[i]) - a[i], 0);
        }
        System.out.println("Rain Water trapped : "+res);
    }
}
