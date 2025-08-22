package a8;

import W7.a;
import java.util.Iterator;

/* renamed from: a8.d  reason: case insensitive filesystem */
public class C0274d implements Iterable, a {

    /* renamed from: a  reason: collision with root package name */
    public final long f6756a;

    /* renamed from: b  reason: collision with root package name */
    public final long f6757b;

    /* renamed from: c  reason: collision with root package name */
    public final long f6758c;

    public C0274d(long j, long j5, long j9) {
        int i6 = (j9 > 0 ? 1 : (j9 == 0 ? 0 : -1));
        if (i6 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j9 != Long.MIN_VALUE) {
            this.f6756a = j;
            if (i6 > 0) {
                if (j < j5) {
                    long j10 = j5 % j9;
                    long j11 = j % j9;
                    long j12 = ((j10 < 0 ? j10 + j9 : j10) - (j11 < 0 ? j11 + j9 : j11)) % j9;
                    j5 -= j12 < 0 ? j12 + j9 : j12;
                }
            } else if (i6 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            } else if (j > j5) {
                long j13 = -j9;
                long j14 = j % j13;
                long j15 = j5 % j13;
                long j16 = ((j14 < 0 ? j14 + j13 : j14) - (j15 < 0 ? j15 + j13 : j15)) % j13;
                j5 += j16 < 0 ? j16 + j13 : j16;
            }
            this.f6757b = j5;
            this.f6758c = j9;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C0274d) {
            if (!isEmpty() || !((C0274d) obj).isEmpty()) {
                C0274d dVar = (C0274d) obj;
                if (!(this.f6756a == dVar.f6756a && this.f6757b == dVar.f6757b && this.f6758c == dVar.f6758c)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = (long) 31;
        long j5 = this.f6756a;
        long j9 = this.f6757b;
        long j10 = (((j5 ^ (j5 >>> 32)) * j) + (j9 ^ (j9 >>> 32))) * j;
        long j11 = this.f6758c;
        return (int) (j10 + (j11 ^ (j11 >>> 32)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0012 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isEmpty() {
        /*
            r11 = this;
            long r0 = r11.f6758c
            r2 = 0
            r4 = 0
            r5 = 1
            long r6 = r11.f6757b
            long r8 = r11.f6756a
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 <= 0) goto L_0x0014
            if (r0 <= 0) goto L_0x0017
        L_0x0012:
            r4 = 1
            goto L_0x0017
        L_0x0014:
            if (r0 >= 0) goto L_0x0017
            goto L_0x0012
        L_0x0017:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.C0274d.isEmpty():boolean");
    }

    public final Iterator iterator() {
        return new C0275e(this.f6756a, this.f6757b, this.f6758c);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.f6757b;
        long j5 = this.f6756a;
        long j9 = this.f6758c;
        if (j9 > 0) {
            sb.append(j5);
            sb.append("..");
            sb.append(j);
            sb.append(" step ");
            sb.append(j9);
        } else {
            sb = new StringBuilder();
            sb.append(j5);
            sb.append(" downTo ");
            sb.append(j);
            sb.append(" step ");
            sb.append(-j9);
        }
        return sb.toString();
    }
}
