class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        do{
            slow = getNext(slow);
            fast = getNext(getNext(fast));
        } while(slow != fast);

        return slow == 1;
    }

    public static int getNext(int num){
        int sum = 0;

        while(num > 0){
            int rem = num % 10;
            sum += rem * rem;
            num /= 10;
        }

        return sum;
    }
}