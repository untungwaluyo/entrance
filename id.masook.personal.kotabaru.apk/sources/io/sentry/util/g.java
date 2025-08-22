package io.sentry.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

public final class g implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicLong f19465b = new AtomicLong(8682522807148012L);

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f19466a;

    public g() {
        AtomicLong atomicLong;
        long j;
        long j5;
        do {
            atomicLong = f19465b;
            j = atomicLong.get();
            j5 = 1181783497276652981L * j;
        } while (!atomicLong.compareAndSet(j, j5));
        this.f19466a = new AtomicLong(((System.nanoTime() ^ j5) ^ 25214903917L) & 281474976710655L);
    }

    public final int a(int i6) {
        long j;
        long j5;
        AtomicLong atomicLong = this.f19466a;
        do {
            j = atomicLong.get();
            j5 = ((25214903917L * j) + 11) & 281474976710655L;
        } while (!atomicLong.compareAndSet(j, j5));
        return (int) (j5 >>> (48 - i6));
    }

    public final void b(byte[] bArr) {
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int a3 = a(32);
            int min = Math.min(length - i6, 4);
            while (true) {
                int i9 = min - 1;
                if (min > 0) {
                    bArr[i6] = (byte) a3;
                    a3 >>= 8;
                    i6++;
                    min = i9;
                }
            }
        }
    }

    public final double c() {
        return ((double) ((((long) a(26)) << 27) + ((long) a(27)))) * 1.1102230246251565E-16d;
    }
}
