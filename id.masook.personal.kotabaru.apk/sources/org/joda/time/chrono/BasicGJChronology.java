package org.joda.time.chrono;

abstract class BasicGJChronology extends BasicChronology {

    /* renamed from: s0  reason: collision with root package name */
    public static final int[] f21490s0 = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final long serialVersionUID = 538276888268L;

    /* renamed from: t0  reason: collision with root package name */
    public static final int[] f21491t0 = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    /* renamed from: u0  reason: collision with root package name */
    public static final long[] f21492u0 = new long[12];
    public static final long[] v0 = new long[12];

    static {
        long j = 0;
        long j5 = 0;
        int i6 = 0;
        while (i6 < 11) {
            j += ((long) f21490s0[i6]) * 86400000;
            int i9 = i6 + 1;
            f21492u0[i9] = j;
            j5 += ((long) f21491t0[i6]) * 86400000;
            v0[i9] = j5;
            i6 = i9;
        }
    }

    public final int d0(int i6, int i9) {
        if (t0(i6)) {
            return f21491t0[i9 - 1];
        }
        return f21490s0[i9 - 1];
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0035 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0038 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0048 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004b A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0060 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0063 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0071 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0074 A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int j0(int r13, long r14) {
        /*
            r12 = this;
            long r0 = r12.q0(r13)
            long r14 = r14 - r0
            r0 = 10
            long r14 = r14 >> r0
            int r15 = (int) r14
            boolean r13 = r12.t0(r13)
            r14 = 12
            r1 = 11
            r2 = 9
            r3 = 8
            r4 = 7
            r5 = 6
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            r11 = 2615625(0x27e949, float:3.665271E-39)
            if (r13 == 0) goto L_0x0077
            r13 = 15356250(0xea515a, float:2.151869E-38)
            if (r15 >= r13) goto L_0x004e
            r13 = 7678125(0x7528ad, float:1.0759345E-38)
            if (r15 >= r13) goto L_0x003b
            if (r15 >= r11) goto L_0x0030
        L_0x002d:
            r0 = 1
            goto L_0x00b3
        L_0x0030:
            r13 = 5062500(0x4d3f64, float:7.094073E-39)
            if (r15 >= r13) goto L_0x0038
        L_0x0035:
            r0 = 2
            goto L_0x00b3
        L_0x0038:
            r0 = 3
            goto L_0x00b3
        L_0x003b:
            r13 = 10209375(0x9bc85f, float:1.4306382E-38)
            if (r15 >= r13) goto L_0x0043
        L_0x0040:
            r0 = 4
            goto L_0x00b3
        L_0x0043:
            r13 = 12825000(0xc3b1a8, float:1.7971653E-38)
            if (r15 >= r13) goto L_0x004b
        L_0x0048:
            r0 = 5
            goto L_0x00b3
        L_0x004b:
            r0 = 6
            goto L_0x00b3
        L_0x004e:
            r13 = 23118750(0x160c39e, float:4.128265E-38)
            if (r15 >= r13) goto L_0x0066
            r13 = 17971875(0x1123aa3, float:2.6858035E-38)
            if (r15 >= r13) goto L_0x005b
        L_0x0058:
            r0 = 7
            goto L_0x00b3
        L_0x005b:
            r13 = 20587500(0x13a23ec, float:3.4188577E-38)
            if (r15 >= r13) goto L_0x0063
        L_0x0060:
            r0 = 8
            goto L_0x00b3
        L_0x0063:
            r0 = 9
            goto L_0x00b3
        L_0x0066:
            r13 = 25734375(0x188ace7, float:5.020661E-38)
            if (r15 >= r13) goto L_0x006c
            goto L_0x00b3
        L_0x006c:
            r13 = 28265625(0x1af4c99, float:6.439476E-38)
            if (r15 >= r13) goto L_0x0074
        L_0x0071:
            r0 = 11
            goto L_0x00b3
        L_0x0074:
            r0 = 12
            goto L_0x00b3
        L_0x0077:
            r13 = 15271875(0xe907c3, float:2.1400455E-38)
            if (r15 >= r13) goto L_0x0096
            r13 = 7593750(0x73df16, float:1.064111E-38)
            if (r15 >= r13) goto L_0x008a
            if (r15 >= r11) goto L_0x0084
            goto L_0x002d
        L_0x0084:
            r13 = 4978125(0x4bf5cd, float:6.975839E-39)
            if (r15 >= r13) goto L_0x0038
            goto L_0x0035
        L_0x008a:
            r13 = 10125000(0x9a7ec8, float:1.4188147E-38)
            if (r15 >= r13) goto L_0x0090
            goto L_0x0040
        L_0x0090:
            r13 = 12740625(0xc26811, float:1.7853418E-38)
            if (r15 >= r13) goto L_0x004b
            goto L_0x0048
        L_0x0096:
            r13 = 23034375(0x15f7a07, float:4.1046182E-38)
            if (r15 >= r13) goto L_0x00a7
            r13 = 17887500(0x110f10c, float:2.6621566E-38)
            if (r15 >= r13) goto L_0x00a1
            goto L_0x0058
        L_0x00a1:
            r13 = 20503125(0x138da55, float:3.3952108E-38)
            if (r15 >= r13) goto L_0x0063
            goto L_0x0060
        L_0x00a7:
            r13 = 25650000(0x1876350, float:4.9733674E-38)
            if (r15 >= r13) goto L_0x00ad
            goto L_0x00b3
        L_0x00ad:
            r13 = 28181250(0x1ae0302, float:6.392182E-38)
            if (r15 >= r13) goto L_0x0074
            goto L_0x0071
        L_0x00b3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.chrono.BasicGJChronology.j0(int, long):int");
    }

    public final long k0(int i6, int i9) {
        if (t0(i6)) {
            return v0[i9 - 1];
        }
        return f21492u0[i9 - 1];
    }

    public final long p0(long j, long j5) {
        int o02 = o0(j);
        int o03 = o0(j5);
        long q02 = j - q0(o02);
        long q03 = j5 - q0(o03);
        if (q03 >= 5097600000L) {
            if (t0(o03)) {
                if (!t0(o02)) {
                    q03 -= 86400000;
                }
            } else if (q02 >= 5097600000L && t0(o02)) {
                q02 -= 86400000;
            }
        }
        int i6 = o02 - o03;
        if (q02 < q03) {
            i6--;
        }
        return (long) i6;
    }

    public final boolean s0(long j) {
        if (this.f21470y.c(j) != 29 || !this.f21441D.z(j)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0023, code lost:
        if (t0(r6) == false) goto L_0x0030;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long u0(int r6, long r7) {
        /*
            r5 = this;
            int r0 = r5.o0(r7)
            long r1 = r5.q0(r0)
            long r1 = r7 - r1
            r3 = 86400000(0x5265c00, double:4.2687272E-316)
            long r1 = r1 / r3
            int r2 = (int) r1
            int r1 = r2 + 1
            int r7 = org.joda.time.chrono.BasicChronology.g0(r7)
            r8 = 59
            if (r1 <= r8) goto L_0x002f
            boolean r8 = r5.t0(r0)
            if (r8 == 0) goto L_0x0026
            boolean r8 = r5.t0(r6)
            if (r8 != 0) goto L_0x002f
            goto L_0x0030
        L_0x0026:
            boolean r8 = r5.t0(r6)
            if (r8 == 0) goto L_0x002f
            int r2 = r2 + 2
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            r8 = 1
            long r0 = r5.r0(r6, r8, r2)
            long r6 = (long) r7
            long r0 = r0 + r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.chrono.BasicGJChronology.u0(int, long):long");
    }
}
