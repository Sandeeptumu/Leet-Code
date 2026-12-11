import java.util.Arrays;

class Solution {
    public double average(int[] salary) {

        int sum = 0;

        for (int i = 0; i < salary.length; i++) {
            sum = sum + salary[i];
        }

        int maximum = Arrays.stream(salary).max().getAsInt();
        int minimum = Arrays.stream(salary).min().getAsInt();

        double avg;

        avg = (double)(sum - maximum - minimum) / (salary.length - 2);

        return avg;
    }
}