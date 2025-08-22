package I8;

import java.util.zip.Inflater;

public final class t implements G {

    /* renamed from: a  reason: collision with root package name */
    public final B f2913a;

    /* renamed from: b  reason: collision with root package name */
    public final Inflater f2914b;

    /* renamed from: c  reason: collision with root package name */
    public int f2915c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2916d;

    public t(B b9, Inflater inflater) {
        this.f2913a = b9;
        this.f2914b = inflater;
    }

    public final I G() {
        return this.f2913a.f2850a.G();
    }

    public final void close() {
        if (!this.f2916d) {
            this.f2914b.end();
            this.f2916d = true;
            this.f2913a.close();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0086 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h(I8.C0109i r11, long r12) {
        /*
            r10 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.k.f(r11, r0)
        L_0x0005:
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x00b5
            boolean r3 = r10.f2916d
            if (r3 != 0) goto L_0x00ad
            I8.B r3 = r10.f2913a
            java.util.zip.Inflater r4 = r10.f2914b
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            r8 = r0
            goto L_0x0082
        L_0x0017:
            r2 = 1
            I8.C r2 = r11.E0(r2)     // Catch:{ DataFormatException -> 0x0070 }
            int r5 = r2.f2855c     // Catch:{ DataFormatException -> 0x0070 }
            int r5 = 8192 - r5
            long r5 = (long) r5     // Catch:{ DataFormatException -> 0x0070 }
            long r5 = java.lang.Math.min(r12, r5)     // Catch:{ DataFormatException -> 0x0070 }
            int r6 = (int) r5     // Catch:{ DataFormatException -> 0x0070 }
            boolean r5 = r4.needsInput()     // Catch:{ DataFormatException -> 0x0070 }
            if (r5 != 0) goto L_0x002d
            goto L_0x0047
        L_0x002d:
            boolean r5 = r3.b()     // Catch:{ DataFormatException -> 0x0070 }
            if (r5 == 0) goto L_0x0034
            goto L_0x0047
        L_0x0034:
            I8.i r5 = r3.f2851b     // Catch:{ DataFormatException -> 0x0070 }
            I8.C r5 = r5.f2892a     // Catch:{ DataFormatException -> 0x0070 }
            kotlin.jvm.internal.k.c(r5)     // Catch:{ DataFormatException -> 0x0070 }
            int r7 = r5.f2855c     // Catch:{ DataFormatException -> 0x0070 }
            int r8 = r5.f2854b     // Catch:{ DataFormatException -> 0x0070 }
            int r7 = r7 - r8
            r10.f2915c = r7     // Catch:{ DataFormatException -> 0x0070 }
            byte[] r5 = r5.f2853a     // Catch:{ DataFormatException -> 0x0070 }
            r4.setInput(r5, r8, r7)     // Catch:{ DataFormatException -> 0x0070 }
        L_0x0047:
            byte[] r5 = r2.f2853a     // Catch:{ DataFormatException -> 0x0070 }
            int r7 = r2.f2855c     // Catch:{ DataFormatException -> 0x0070 }
            int r5 = r4.inflate(r5, r7, r6)     // Catch:{ DataFormatException -> 0x0070 }
            int r6 = r10.f2915c     // Catch:{ DataFormatException -> 0x0070 }
            if (r6 != 0) goto L_0x0054
            goto L_0x0062
        L_0x0054:
            int r7 = r4.getRemaining()     // Catch:{ DataFormatException -> 0x0070 }
            int r6 = r6 - r7
            int r7 = r10.f2915c     // Catch:{ DataFormatException -> 0x0070 }
            int r7 = r7 - r6
            r10.f2915c = r7     // Catch:{ DataFormatException -> 0x0070 }
            long r6 = (long) r6     // Catch:{ DataFormatException -> 0x0070 }
            r3.p0(r6)     // Catch:{ DataFormatException -> 0x0070 }
        L_0x0062:
            if (r5 <= 0) goto L_0x0072
            int r6 = r2.f2855c     // Catch:{ DataFormatException -> 0x0070 }
            int r6 = r6 + r5
            r2.f2855c = r6     // Catch:{ DataFormatException -> 0x0070 }
            long r6 = r11.f2893b     // Catch:{ DataFormatException -> 0x0070 }
            long r8 = (long) r5     // Catch:{ DataFormatException -> 0x0070 }
            long r6 = r6 + r8
            r11.f2893b = r6     // Catch:{ DataFormatException -> 0x0070 }
            goto L_0x0082
        L_0x0070:
            r11 = move-exception
            goto L_0x00a7
        L_0x0072:
            int r5 = r2.f2854b     // Catch:{ DataFormatException -> 0x0070 }
            int r6 = r2.f2855c     // Catch:{ DataFormatException -> 0x0070 }
            if (r5 != r6) goto L_0x0015
            I8.C r5 = r2.a()     // Catch:{ DataFormatException -> 0x0070 }
            r11.f2892a = r5     // Catch:{ DataFormatException -> 0x0070 }
            I8.D.a(r2)     // Catch:{ DataFormatException -> 0x0070 }
            goto L_0x0015
        L_0x0082:
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0087
            return r8
        L_0x0087:
            boolean r0 = r4.finished()
            if (r0 != 0) goto L_0x00a4
            boolean r0 = r4.needsDictionary()
            if (r0 == 0) goto L_0x0094
            goto L_0x00a4
        L_0x0094:
            boolean r0 = r3.b()
            if (r0 != 0) goto L_0x009c
            goto L_0x0005
        L_0x009c:
            java.io.EOFException r11 = new java.io.EOFException
            java.lang.String r12 = "source exhausted prematurely"
            r11.<init>(r12)
            throw r11
        L_0x00a4:
            r11 = -1
            return r11
        L_0x00a7:
            java.io.IOException r12 = new java.io.IOException
            r12.<init>(r11)
            throw r12
        L_0x00ad:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "closed"
            r11.<init>(r12)
            throw r11
        L_0x00b5:
            java.lang.String r11 = "byteCount < 0: "
            java.lang.String r11 = A1.c.h(r12, r11)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.t.h(I8.i, long):long");
    }
}
