/**
 * @param {number[]} nums
 * @param {number} val
 * @return {number}
 */
var removeElement = function(nums, val) {
    let idx = 0;
    for(let t = 0; t < nums.length; t++){
        if(nums[t] !== val){
            nums[idx++] = nums[t];
        }
    }
    return idx;
};