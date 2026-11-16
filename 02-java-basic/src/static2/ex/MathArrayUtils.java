package static2.ex;

public class MathArrayUtils {

    private MathArrayUtils() {}

    public static int sum(int[] values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum;
    }

    public static double average(int[] values) {
        return (double)sum(values)/ values.length;
    }

    public static int max(int[] values) {
        int minVlaue = values[0];
        for (int value : values) {
            if (value < minVlaue) {
                minVlaue = value;
            }
        }
        return minVlaue;
    }

    public static int min(int[] values) {
        int maxValue = values[0];

        for (int value : values) {
            if (value > maxValue) {
                maxValue = value;
            }
        }
        return maxValue;
    }
}
