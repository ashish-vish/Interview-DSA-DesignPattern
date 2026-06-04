package practice;

public class ProductOfEachElementExceptItsIndex {
    static void main() {
        int[] nums = {2,3,4,5};
        int length = nums.length;
        int[] left = new int[nums.length];
        int[] right = new int[nums.length];
        int[] result = new int[nums.length];

        left[0] = 1;
        right[length-1] = 1;

        for (int i=1; i<length; i++){
            left[i] = left[i-1]*nums[i-1];
        }

        for (int i=length-2; i>=0; i--){
            right[i] = right[i+1]*nums[i+1];
        }

        for (int i=0; i<length; i++){
            result[i] = left[i]*right[i];
        }

        for (int num : result){
            System.out.print(num+" ");
        }
    }
}
