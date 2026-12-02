class Solution {
    public double average(int[] salary) {

        int sum = 0;
        int min = salary[0];
        int max = salary[0];

        for (int num : salary) {
            sum += num;

            if (num < min) {
                min = num;
            }

            if (num > max) {
                max = num;
            }
        }

        return (double) (sum - min - max) / (salary.length - 2);
    }
}