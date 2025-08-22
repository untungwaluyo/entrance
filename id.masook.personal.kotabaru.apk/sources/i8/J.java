package I8;

import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import z4.d;

public final class J extends o {

    /* renamed from: e  reason: collision with root package name */
    public static final y f2869e = d.g("/", false);

    /* renamed from: b  reason: collision with root package name */
    public final y f2870b;

    /* renamed from: c  reason: collision with root package name */
    public final o f2871c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f2872d;

    static {
        String str = y.f2924b;
    }

    public J(y yVar, o oVar, LinkedHashMap linkedHashMap) {
        this.f2870b = yVar;
        this.f2871c = oVar;
        this.f2872d = linkedHashMap;
    }

    public final void b(y yVar) {
        k.f(yVar, "dir");
        throw new IOException("zip file systems are read-only");
    }

    public final void c(y yVar) {
        k.f(yVar, "path");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0054 A[SYNTHETIC, Splitter:B:24:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005d A[SYNTHETIC, Splitter:B:29:0x005d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final C.f n(I8.y r25) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            java.lang.String r2 = "path"
            kotlin.jvm.internal.k.f(r0, r2)
            I8.y r2 = f2869e
            r2.getClass()
            r3 = 1
            I8.y r0 = J8.c.b(r2, r0, r3)
            java.util.LinkedHashMap r2 = r1.f2872d
            java.lang.Object r0 = r2.get(r0)
            J8.f r0 = (J8.f) r0
            r2 = 0
            if (r0 != 0) goto L_0x001f
            return r2
        L_0x001f:
            r4 = -1
            long r6 = r0.f3242h
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 == 0) goto L_0x0070
            I8.o r4 = r1.f2871c
            I8.y r5 = r1.f2870b
            I8.u r4 = r4.o(r5)
            I8.n r5 = r4.e(r6)     // Catch:{ all -> 0x005e }
            I8.B r5 = com.bumptech.glide.d.b(r5)     // Catch:{ all -> 0x005e }
            J8.f r6 = J8.b.f(r5, r0)     // Catch:{ all -> 0x0045 }
            kotlin.jvm.internal.k.c(r6)     // Catch:{ all -> 0x0045 }
            r5.close()     // Catch:{ all -> 0x0043 }
            r0 = r2
            goto L_0x0052
        L_0x0043:
            r0 = move-exception
            goto L_0x0052
        L_0x0045:
            r0 = move-exception
            r6 = r0
            r5.close()     // Catch:{ all -> 0x004b }
            goto L_0x0050
        L_0x004b:
            r0 = move-exception
            r5 = r0
            android.support.v4.media.session.i.a(r6, r5)     // Catch:{ all -> 0x005e }
        L_0x0050:
            r0 = r6
            r6 = r2
        L_0x0052:
            if (r0 != 0) goto L_0x005d
            r4.close()     // Catch:{ all -> 0x0059 }
            r0 = r2
            goto L_0x005a
        L_0x0059:
            r0 = move-exception
        L_0x005a:
            r5 = r0
            r0 = r6
            goto L_0x006c
        L_0x005d:
            throw r0     // Catch:{ all -> 0x005e }
        L_0x005e:
            r0 = move-exception
            r5 = r0
            if (r4 == 0) goto L_0x006b
            r4.close()     // Catch:{ all -> 0x0066 }
            goto L_0x006b
        L_0x0066:
            r0 = move-exception
            r4 = r0
            android.support.v4.media.session.i.a(r5, r4)
        L_0x006b:
            r0 = r2
        L_0x006c:
            if (r5 != 0) goto L_0x006f
            goto L_0x0070
        L_0x006f:
            throw r5
        L_0x0070:
            C.f r12 = new C.f
            boolean r6 = r0.f3236b
            r5 = r6 ^ 1
            if (r6 == 0) goto L_0x007a
            r8 = r2
            goto L_0x0081
        L_0x007a:
            long r7 = r0.f3240f
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            r8 = r4
        L_0x0081:
            r9 = 11644473600000(0xa9730b66800, double:5.7531343696653E-311)
            r4 = 10000(0x2710, float:1.4013E-41)
            r13 = 1000(0x3e8, double:4.94E-321)
            java.lang.Long r7 = r0.f3246m
            if (r7 == 0) goto L_0x009a
            long r15 = r7.longValue()
            long r2 = (long) r4
            long r15 = r15 / r2
            long r15 = r15 - r9
            java.lang.Long r2 = java.lang.Long.valueOf(r15)
            goto L_0x00ab
        L_0x009a:
            java.lang.Integer r2 = r0.f3249p
            if (r2 == 0) goto L_0x00aa
            int r2 = r2.intValue()
            long r2 = (long) r2
            long r2 = r2 * r13
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            goto L_0x00ab
        L_0x00aa:
            r2 = 0
        L_0x00ab:
            java.lang.Long r3 = r0.f3244k
            if (r3 == 0) goto L_0x00bb
            long r15 = r3.longValue()
            long r13 = (long) r4
            long r15 = r15 / r13
            long r15 = r15 - r9
            java.lang.Long r3 = java.lang.Long.valueOf(r15)
            goto L_0x0112
        L_0x00bb:
            java.lang.Integer r3 = r0.f3247n
            if (r3 == 0) goto L_0x00cd
            int r3 = r3.intValue()
            long r13 = (long) r3
            r15 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r15
            java.lang.Long r3 = java.lang.Long.valueOf(r13)
            goto L_0x0112
        L_0x00cd:
            r3 = -1
            int r11 = r0.j
            if (r11 == r3) goto L_0x0111
            if (r11 != r3) goto L_0x00d5
            goto L_0x0111
        L_0x00d5:
            int r3 = r0.f3243i
            int r13 = r3 >> 9
            r13 = r13 & 127(0x7f, float:1.78E-43)
            int r13 = r13 + 1980
            int r14 = r3 >> 5
            r14 = r14 & 15
            r20 = r3 & 31
            int r3 = r11 >> 11
            r21 = r3 & 31
            int r3 = r11 >> 5
            r22 = r3 & 63
            r3 = r11 & 31
            r7 = 1
            int r23 = r3 << 1
            java.util.GregorianCalendar r3 = new java.util.GregorianCalendar
            r3.<init>()
            r11 = 14
            r15 = 0
            r3.set(r11, r15)
            int r19 = r14 + -1
            r17 = r3
            r18 = r13
            r17.set(r18, r19, r20, r21, r22, r23)
            java.util.Date r3 = r3.getTime()
            long r13 = r3.getTime()
            java.lang.Long r3 = java.lang.Long.valueOf(r13)
            goto L_0x0112
        L_0x0111:
            r3 = 0
        L_0x0112:
            java.lang.Long r7 = r0.f3245l
            if (r7 == 0) goto L_0x0123
            long r13 = r7.longValue()
            long r0 = (long) r4
            long r13 = r13 / r0
            long r13 = r13 - r9
            java.lang.Long r0 = java.lang.Long.valueOf(r13)
        L_0x0121:
            r11 = r0
            goto L_0x0136
        L_0x0123:
            java.lang.Integer r0 = r0.f3248o
            if (r0 == 0) goto L_0x0135
            int r0 = r0.intValue()
            long r0 = (long) r0
            r9 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r9
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L_0x0121
        L_0x0135:
            r11 = 0
        L_0x0136:
            r7 = 0
            r4 = r12
            r9 = r2
            r10 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.J.n(I8.y):C.f");
    }

    public final u o(y yVar) {
        throw new UnsupportedOperationException("not implemented yet!");
    }
}
