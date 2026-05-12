public class Solution {
    public static void task01() {
        
        Integer[] nums = {35, 40, 21, 83, 19, 55};

        int n = nums.length;
        int min = nums[0];

        for(int i=1; i<n; i++) {
            if(nums[i] < min) {
                min = nums[i];
            }
        }

        System.out.println("Legkisebb: " + min);

    }
}
