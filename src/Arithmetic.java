import java.util.stream.LongStream;

public class Arithmetic {
    public static long getArithmeticProgressionSum(int a, int b) {
        if (a >= b) return 0;

        return LongStream.range(a,b).sum();
    }
}
