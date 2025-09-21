package br.com.infnet;

public class MathFunctions {

    private final MathLogger logger;

    public MathFunctions(MathLogger logger) {
        this.logger = logger;
    }

    public int MultiplyByTwo(int number) {
        int result = number * 2;
        if (logger != null) {
            logger.log("MultiplyByTwo", new int[]{number});
        }
        return result;
    }

    public int[] GenerateMultiplicationTable(int number, int limit) {
        int[] result = new int[limit];
        for (int i = 0; i < limit; i++) {
            result[i] = number * (i + 1);
        }
        if (logger != null) {
            logger.log("GenerateMultiplicationTable", new int[]{number, limit});
        }
        return result;
    }

    public boolean IsPrime(int number) {
        if (number <= 1) {
            if (logger != null) logger.log("IsPrime", new int[]{number});
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                if (logger != null) logger.log("IsPrime", new int[]{number});
                return false;
            }
        }
        if (logger != null) {
            logger.log("IsPrime", new int[]{number});
        }
        return true;
    }

    public double CalculateAverage(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty.");
        }

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double result = (double) sum / numbers.length;

        if (logger != null) {
            logger.log("CalculateAverage", numbers);
        }
        return result;
    }
}
