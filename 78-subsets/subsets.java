
import java.util.*;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        findSubsets(0, nums, current, result);

        return result;
    }

    void findSubsets(int index, int[] nums,
                     List<Integer> current,
                     List<List<Integer>> result) {

        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Include the current element
        current.add(nums[index]);
        findSubsets(index + 1, nums, current, result);

        // Backtrack: remove the last element
        current.remove(current.size() - 1);

        // Exclude the current element
        findSubsets(index + 1, nums, current, result);
    }
}
