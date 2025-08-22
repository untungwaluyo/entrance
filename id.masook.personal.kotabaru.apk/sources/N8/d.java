package N8;

import org.joda.time.DurationFieldType;

public abstract class d implements Comparable {
    public abstract long a(int i6, long j);

    public abstract long b(long j, long j5);

    public abstract int c(long j, long j5);

    public abstract long d(long j, long j5);

    public abstract DurationFieldType e();

    public abstract long f();

    public abstract boolean g();

    public abstract boolean h();

    public final long i(int i6, long j) {
        if (i6 != Integer.MIN_VALUE) {
            return a(-i6, j);
        }
        long j5 = (long) i6;
        if (j5 != Long.MIN_VALUE) {
            return b(j, -j5);
        }
        throw new ArithmeticException("Long.MIN_VALUE cannot be negated");
    }
}
