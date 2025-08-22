package w8;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q8.C1656v;
import r8.C1683e;

public final class c extends a {

    /* renamed from: e  reason: collision with root package name */
    public long f23938e = -1;

    /* renamed from: f  reason: collision with root package name */
    public boolean f23939f = true;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ g f23940g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(g gVar, C1656v vVar) {
        super(gVar, vVar);
        k.f(vVar, "url");
        this.f23940g = gVar;
    }

    public final void close() {
        if (!this.f23933c) {
            if (this.f23939f && !C1683e.d(this, TimeUnit.MILLISECONDS)) {
                this.f23940g.f23949b.g();
                a(g.f23947g);
            }
            this.f23933c = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0072, code lost:
        if (r12 == 0) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0075, code lost:
        v7.C1806a.a(16);
        r2 = java.lang.Integer.toString(r7, 16);
        kotlin.jvm.internal.k.e(r2, "toString(...)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008e, code lost:
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r2));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long h(I8.C0109i r17, long r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            java.lang.String r4 = "sink"
            kotlin.jvm.internal.k.f(r0, r4)
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 < 0) goto L_0x0156
            boolean r6 = r1.f23933c
            if (r6 != 0) goto L_0x014e
            boolean r6 = r1.f23939f
            r7 = -1
            if (r6 != 0) goto L_0x001c
            return r7
        L_0x001c:
            long r9 = r1.f23938e
            w8.g r6 = r1.f23940g
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 == 0) goto L_0x002c
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 != 0) goto L_0x0029
            goto L_0x002c
        L_0x0029:
            r4 = r7
            goto L_0x0102
        L_0x002c:
            java.lang.String r11 = "expected chunk size and optional extensions but was \""
            int r12 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x003c
            I8.B r9 = r6.f23950c
            r12 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9.y(r12)
        L_0x003c:
            I8.B r9 = r6.f23950c     // Catch:{ NumberFormatException -> 0x00bd }
            r12 = 1
            r9.n0(r12)     // Catch:{ NumberFormatException -> 0x00bd }
            r10 = 0
            r12 = 0
        L_0x0045:
            int r13 = r12 + 1
            long r14 = (long) r13     // Catch:{ NumberFormatException -> 0x00bd }
            boolean r14 = r9.L(r14)     // Catch:{ NumberFormatException -> 0x00bd }
            I8.i r15 = r9.f2851b     // Catch:{ NumberFormatException -> 0x00bd }
            if (r14 == 0) goto L_0x008f
            long r7 = (long) r12     // Catch:{ NumberFormatException -> 0x00bd }
            byte r7 = r15.t(r7)     // Catch:{ NumberFormatException -> 0x00bd }
            r8 = 48
            if (r7 < r8) goto L_0x005d
            r8 = 57
            if (r7 <= r8) goto L_0x006e
        L_0x005d:
            r8 = 97
            if (r7 < r8) goto L_0x0065
            r8 = 102(0x66, float:1.43E-43)
            if (r7 <= r8) goto L_0x006e
        L_0x0065:
            r8 = 65
            if (r7 < r8) goto L_0x0072
            r8 = 70
            if (r7 <= r8) goto L_0x006e
            goto L_0x0072
        L_0x006e:
            r12 = r13
            r7 = -1
            goto L_0x0045
        L_0x0072:
            if (r12 == 0) goto L_0x0075
            goto L_0x008f
        L_0x0075:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException     // Catch:{ NumberFormatException -> 0x00bd }
            r2 = 16
            v7.C1806a.a(r2)     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.String r2 = java.lang.Integer.toString(r7, r2)     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.k.e(r2, r3)     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.String r3 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r2 = r3.concat(r2)     // Catch:{ NumberFormatException -> 0x00bd }
            r0.<init>(r2)     // Catch:{ NumberFormatException -> 0x00bd }
            throw r0     // Catch:{ NumberFormatException -> 0x00bd }
        L_0x008f:
            long r7 = r15.v0()     // Catch:{ NumberFormatException -> 0x00bd }
            r1.f23938e = r7     // Catch:{ NumberFormatException -> 0x00bd }
            I8.B r7 = r6.f23950c     // Catch:{ NumberFormatException -> 0x00bd }
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r7 = r7.y(r8)     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.CharSequence r7 = d8.l.e0(r7)     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.String r7 = r7.toString()     // Catch:{ NumberFormatException -> 0x00bd }
            long r8 = r1.f23938e     // Catch:{ NumberFormatException -> 0x00bd }
            int r12 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r12 < 0) goto L_0x0128
            int r8 = r7.length()     // Catch:{ NumberFormatException -> 0x00bd }
            if (r8 <= 0) goto L_0x00c0
            java.lang.String r8 = ";"
            boolean r8 = d8.s.A(r7, r8, r10)     // Catch:{ NumberFormatException -> 0x00bd }
            if (r8 == 0) goto L_0x0128
            goto L_0x00c0
        L_0x00bd:
            r0 = move-exception
            goto L_0x0144
        L_0x00c0:
            long r7 = r1.f23938e
            int r9 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r9 != 0) goto L_0x00f9
            r1.f23939f = r10
            H0.h r4 = r6.f23953f
            r4.getClass()
            Y1.e r5 = new Y1.e
            r7 = 2
            r5.<init>(r7)
        L_0x00d3:
            java.lang.Object r7 = r4.f1666c
            I8.B r7 = (I8.B) r7
            long r8 = r4.f1665b
            java.lang.String r7 = r7.y(r8)
            long r8 = r4.f1665b
            int r10 = r7.length()
            long r10 = (long) r10
            long r8 = r8 - r10
            r4.f1665b = r8
            int r8 = r7.length()
            if (r8 != 0) goto L_0x00f5
            q8.t r4 = r5.e()
            r1.a(r4)
            goto L_0x00f9
        L_0x00f5:
            r5.b(r7)
            goto L_0x00d3
        L_0x00f9:
            boolean r4 = r1.f23939f
            if (r4 != 0) goto L_0x0100
            r4 = -1
            return r4
        L_0x0100:
            r4 = -1
        L_0x0102:
            long r7 = r1.f23938e
            long r2 = java.lang.Math.min(r2, r7)
            long r2 = super.h(r0, r2)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x0116
            long r4 = r1.f23938e
            long r4 = r4 - r2
            r1.f23938e = r4
            return r2
        L_0x0116:
            v8.c r0 = r6.f23949b
            r0.g()
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r2 = "unexpected end of stream"
            r0.<init>(r2)
            q8.t r2 = w8.g.f23947g
            r1.a(r2)
            throw r0
        L_0x0128:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x00bd }
            r2.<init>(r11)     // Catch:{ NumberFormatException -> 0x00bd }
            long r3 = r1.f23938e     // Catch:{ NumberFormatException -> 0x00bd }
            r2.append(r3)     // Catch:{ NumberFormatException -> 0x00bd }
            r2.append(r7)     // Catch:{ NumberFormatException -> 0x00bd }
            r3 = 34
            r2.append(r3)     // Catch:{ NumberFormatException -> 0x00bd }
            java.lang.String r2 = r2.toString()     // Catch:{ NumberFormatException -> 0x00bd }
            r0.<init>(r2)     // Catch:{ NumberFormatException -> 0x00bd }
            throw r0     // Catch:{ NumberFormatException -> 0x00bd }
        L_0x0144:
            java.net.ProtocolException r2 = new java.net.ProtocolException
            java.lang.String r0 = r0.getMessage()
            r2.<init>(r0)
            throw r2
        L_0x014e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            r0.<init>(r2)
            throw r0
        L_0x0156:
            java.lang.String r0 = "byteCount < 0: "
            java.lang.String r0 = A1.c.h(r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: w8.c.h(I8.i, long):long");
    }
}
