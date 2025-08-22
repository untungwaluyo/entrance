package io.sentry;

public abstract class E1 implements Comparable {
    /* renamed from: a */
    public int compareTo(E1 e12) {
        return Long.valueOf(d()).compareTo(Long.valueOf(e12.d()));
    }

    public long b(E1 e12) {
        return d() - e12.d();
    }

    public long c(E1 e12) {
        if (e12 == null || compareTo(e12) >= 0) {
            return d();
        }
        return e12.d();
    }

    public abstract long d();
}
