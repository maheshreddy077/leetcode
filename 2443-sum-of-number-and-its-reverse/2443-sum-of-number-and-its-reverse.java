class Solution {
    private int revNum(int num) {
        int number = 0;
        while (num != 0) {
            int rem = num % 10;
            number = number * 10 + rem;
            num /= 10;
        }
        return number;
    }

    public boolean sumOfNumberAndReverse(int num) {

        for (int n = 0; n <= num; n++) {
            int rev = revNum(n);
            if (n + rev == num) {
                return true;
            }
        }
        return false;
    }
}