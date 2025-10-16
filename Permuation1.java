class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> resultList = new ArrayList<>();
        // Start backtracking with empty temp list
        backtrack(resultList, new ArrayList<>(), nums);
        return resultList;
    }

    public void backtrack(List<List<Integer>> resultList, ArrayList<Integer> tempList, int[] nums){
        // Base case: tempList has all numbers → valid permutation
        if(tempList.size() == nums.length){
            resultList.add(new ArrayList<>(tempList)); // Add a copy
            return;
        }

        for(int number : nums){
            if(tempList.contains(number)) 
                continue; // Skip if already used
            
            tempList.add(number); // Choose number
            backtrack(resultList, tempList, nums); // Explore further
            tempList.remove(tempList.size() - 1); // Backtrack
        }
    }
}
