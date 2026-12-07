class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        List<List<Integer>> indiceSave = new ArrayList<List<Integer>>();

        for (int i = 0; i < nums.length; i++) {
            int j = 0;
            int k = nums.length - 1;

            while (j < k) {
                if (j == i) {
                    j++;
                }

                if (k == i) {
                    k--;
                }

                if (j >= k) {
                    break;
                }

                List<Integer> indice = new ArrayList<Integer>();
                indice.add(i);
                indice.add(j);
                indice.add(k);

                indice.sort(null);

                int calc = nums[i] + nums[j] + nums[k];

                if (calc == 0 && !indiceSave.contains(indice)) {
                    List<Integer> temp = new ArrayList<Integer>();
                    ;
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);

                    temp.sort(null);

                    if (!res.contains(temp)) {
                        res.add(temp);
                        indiceSave.add(indice);
                    }
                }

                if (calc > 0) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return res;
    }
}
