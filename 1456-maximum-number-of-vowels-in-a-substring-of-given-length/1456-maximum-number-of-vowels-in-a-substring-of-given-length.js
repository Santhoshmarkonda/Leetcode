/**
 * @param {string} s
 * @param {number} k
 * @return {number}
 */
var maxVowels = function(s, k) {
    let l=0;
    let vowels=0;
    let ans = 0;
    for(let r=0;r<s.length;r++){
        if('aeiou'.includes(s[r])){
            vowels++;
        }
        while((r - l + 1) > k){
            if('aeiou'.includes(s[l])){
                vowels--;
            }
            l++;
        }
        ans = Math.max(ans, vowels);
    }
    return ans;
};