

/*  
    Weekly Contest 503
    3940. Limit Occurrences in Sorted Array
    3941. Password Strength
    3942. Minimum Operations to Sort a Permutation
    3943. Number of Pairs After Increment
*/






// 3940. Limit Occurrences in Sorted Array
class Solution1 {
    public int[] limitOccurrences(int[] nums, int k) {
        Stack<Integer> st = new Stack<>();

        for(int val : nums){
            st.push(val);
        }

        List<Integer> list = new ArrayList<>();
        
        while(!st.isEmpty()){
            
            int val = st.peek();
            int size = k;

            while(!st.isEmpty() && size != 0 && val == st.peek()){
                list.add(st.pop());
                size--;
            }

            while(!st.isEmpty() && val == st.peek()){
                st.pop();
            }
        }

        int[] ans = new int[list.size()];

        for(int i = list.size()-1; i >= 0; i--){
            ans[list.size()-1-i] = list.get(i);
        }

        return ans;
    }
}





// 3941. Password Strength
class Solution2{
    public int passwordStrength(String password) {
        
        Set<Character> set = new HashSet<>();
        int strength = 0;

        for(char ch : password.toCharArray()){
            set.add(ch);
        }


        for(int ch : set){
            if(ch >= 'a' && ch <= 'z'){
                strength += 1;
            }
            else if(ch >= 'A' && ch <= 'Z'){
                strength += 2;
            }
            else if(ch >= '0' && ch <='9'){
                strength += 3;
            }
            else{
                strength += 5;
            }
        }

        return strength;
    }
}



// 3942. Minimum Operations to Sort a Permutation
class Solution3{
    public void reverse(int[] nums){
        
        int si = 0, ei = nums.length-1;

        while(si < ei){

            //Swap
            int temp = nums[si];
            nums[si] = nums[ei];
            nums[ei] = temp;

            si++;
            ei--;
        }

    }
    public int anticlockWise(int[] nums){
        int idx = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] > nums[idx]){
                idx = i;
            }
        }

        return 1 + idx;
    }
    public int clockWise(int[] nums){
        int idx = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] < nums[idx]){
                idx = i;
            }
        }

        return idx;
    }
    public char getDirection(int[] nums) {
        int n = nums.length;

        int zeroIdx = 0;
        while (nums[zeroIdx] != 0) {
            zeroIdx++;
        }

        boolean clockwise = true;
        for (int k = 0; k < n; k++) {
            if (nums[(zeroIdx + k) % n] != k) {
                clockwise = false;
                break;
            }
        }

        if (clockwise) return 'R';

        boolean antiClockwise = true;
        for (int k = 0; k < n; k++) {
            if (nums[(zeroIdx - k + n) % n] != k) {
                antiClockwise = false;
                break;
            }
        }

        if (antiClockwise) return 'L';
        return 'N';
    }
    public int minOperations(int[] nums){
        
        int n = nums.length;
        char dir = getDirection(nums);

        if(dir == 'N') return -1;
        int minOp = n;  


        // anticlock wise
        if(dir == 'L'){

            int case1 = anticlockWise(nums);
            reverse(nums);
            int case2 = 1 + clockWise(nums);

            minOp = Math.min(minOp, Math.min(case1, case2));
        }
        else{   // clock wise
            
            int case1 = clockWise(nums);
            reverse(nums);
            int case2 = 1 + anticlockWise(nums);

            minOp = Math.min(minOp, Math.min(case1, case2));
        }

        
        return minOp;
    }
}