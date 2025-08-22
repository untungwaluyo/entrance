package D8;

import I7.n;
import I8.l;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.k;

public final class b {

    /* renamed from: b  reason: collision with root package name */
    public static final l f675b;

    /* renamed from: c  reason: collision with root package name */
    public static final List f676c = V3.b.F("*");

    /* renamed from: d  reason: collision with root package name */
    public static final b f677d = new b(new a(0));

    /* renamed from: a  reason: collision with root package name */
    public final a f678a;

    static {
        byte[] copyOf = Arrays.copyOf(new byte[]{42}, 1);
        k.e(copyOf, "copyOf(...)");
        f675b = new l(copyOf);
    }

    public b(a aVar) {
        this.f678a = aVar;
    }

    public static List b(String str) {
        int i6 = 0;
        List Y8 = d8.l.Y(str, new char[]{'.'});
        if (!k.a(n.c0(Y8), "")) {
            return Y8;
        }
        int size = Y8.size() - 1;
        if (size >= 0) {
            i6 = size;
        }
        return n.m0(i6, Y8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        if (r4 != false) goto L_0x0029;
     */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0136 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String a(java.lang.String r13) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = java.net.IDN.toUnicode(r13)
            kotlin.jvm.internal.k.c(r2)
            java.util.List r2 = b(r2)
            D8.a r3 = r12.f678a
            java.lang.Object r4 = r3.f671c
            java.util.concurrent.atomic.AtomicBoolean r4 = (java.util.concurrent.atomic.AtomicBoolean) r4
            boolean r4 = r4.get()
            if (r4 != 0) goto L_0x0050
            java.lang.Object r4 = r3.f671c
            java.util.concurrent.atomic.AtomicBoolean r4 = (java.util.concurrent.atomic.AtomicBoolean) r4
            boolean r4 = r4.compareAndSet(r0, r1)
            if (r4 == 0) goto L_0x0050
            r4 = 0
        L_0x0024:
            r3.r()     // Catch:{ InterruptedIOException -> 0x0041, IOException -> 0x0033 }
            if (r4 == 0) goto L_0x005f
        L_0x0029:
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
            goto L_0x005f
        L_0x0031:
            r13 = move-exception
            goto L_0x0046
        L_0x0033:
            r5 = move-exception
            A8.h r6 = A8.h.f160a     // Catch:{ all -> 0x0031 }
            A8.h r6 = A8.h.f160a     // Catch:{ all -> 0x0031 }
            java.lang.String r7 = "Failed to read public suffix list"
            r8 = 5
            r6.j(r8, r7, r5)     // Catch:{ all -> 0x0031 }
            if (r4 == 0) goto L_0x005f
            goto L_0x0029
        L_0x0041:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x0031 }
            r4 = 1
            goto L_0x0024
        L_0x0046:
            if (r4 == 0) goto L_0x004f
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x004f:
            throw r13
        L_0x0050:
            java.lang.Object r4 = r3.f672d     // Catch:{ InterruptedException -> 0x0058 }
            java.util.concurrent.CountDownLatch r4 = (java.util.concurrent.CountDownLatch) r4     // Catch:{ InterruptedException -> 0x0058 }
            r4.await()     // Catch:{ InterruptedException -> 0x0058 }
            goto L_0x005f
        L_0x0058:
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
        L_0x005f:
            java.lang.Object r4 = r3.f673e
            I8.l r4 = (I8.l) r4
            if (r4 == 0) goto L_0x0184
            int r3 = r2.size()
            I8.l[] r4 = new I8.l[r3]
            r5 = 0
        L_0x006c:
            if (r5 >= r3) goto L_0x007e
            I8.l r6 = I8.l.f2894d
            java.lang.Object r6 = r2.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            I8.l r6 = io.sentry.hints.i.u(r6)
            r4[r5] = r6
            int r5 = r5 + r1
            goto L_0x006c
        L_0x007e:
            r5 = 0
        L_0x007f:
            java.lang.String r6 = "bytes"
            r7 = 0
            if (r5 >= r3) goto L_0x0099
            D8.a r8 = r12.f678a
            java.lang.Object r8 = r8.f673e
            I8.l r8 = (I8.l) r8
            if (r8 == 0) goto L_0x0095
            java.lang.String r8 = F3.e.l(r8, r4, r5)
            if (r8 == 0) goto L_0x0093
            goto L_0x009a
        L_0x0093:
            int r5 = r5 + r1
            goto L_0x007f
        L_0x0095:
            kotlin.jvm.internal.k.m(r6)
            throw r7
        L_0x0099:
            r8 = r7
        L_0x009a:
            if (r3 <= r1) goto L_0x00c0
            java.lang.Object r5 = r4.clone()
            I8.l[] r5 = (I8.l[]) r5
            int r9 = r5.length
            int r9 = r9 - r1
            r10 = 0
        L_0x00a5:
            if (r10 >= r9) goto L_0x00c0
            I8.l r11 = f675b
            r5[r10] = r11
            D8.a r11 = r12.f678a
            java.lang.Object r11 = r11.f673e
            I8.l r11 = (I8.l) r11
            if (r11 == 0) goto L_0x00bc
            java.lang.String r11 = F3.e.l(r11, r5, r10)
            if (r11 == 0) goto L_0x00ba
            goto L_0x00c1
        L_0x00ba:
            int r10 = r10 + r1
            goto L_0x00a5
        L_0x00bc:
            kotlin.jvm.internal.k.m(r6)
            throw r7
        L_0x00c0:
            r11 = r7
        L_0x00c1:
            if (r11 == 0) goto L_0x00de
            int r3 = r3 - r1
            r5 = 0
        L_0x00c5:
            if (r5 >= r3) goto L_0x00de
            D8.a r6 = r12.f678a
            java.lang.Object r6 = r6.f674f
            I8.l r6 = (I8.l) r6
            if (r6 == 0) goto L_0x00d8
            java.lang.String r6 = F3.e.l(r6, r4, r5)
            if (r6 == 0) goto L_0x00d6
            goto L_0x00df
        L_0x00d6:
            int r5 = r5 + r1
            goto L_0x00c5
        L_0x00d8:
            java.lang.String r13 = "exceptionBytes"
            kotlin.jvm.internal.k.m(r13)
            throw r7
        L_0x00de:
            r6 = r7
        L_0x00df:
            r3 = 46
            if (r6 == 0) goto L_0x00f2
            java.lang.String r4 = "!"
            java.lang.String r4 = r4.concat(r6)
            char[] r5 = new char[r1]
            r5[r0] = r3
            java.util.List r3 = d8.l.Y(r4, r5)
            goto L_0x011e
        L_0x00f2:
            if (r8 != 0) goto L_0x00f9
            if (r11 != 0) goto L_0x00f9
            java.util.List r3 = f676c
            goto L_0x011e
        L_0x00f9:
            I7.s r4 = I7.s.f2836a
            if (r8 == 0) goto L_0x0106
            char[] r5 = new char[r1]
            r5[r0] = r3
            java.util.List r5 = d8.l.Y(r8, r5)
            goto L_0x0107
        L_0x0106:
            r5 = r4
        L_0x0107:
            if (r11 == 0) goto L_0x0111
            char[] r4 = new char[r1]
            r4[r0] = r3
            java.util.List r4 = d8.l.Y(r11, r4)
        L_0x0111:
            int r3 = r5.size()
            int r6 = r4.size()
            if (r3 <= r6) goto L_0x011d
            r3 = r5
            goto L_0x011e
        L_0x011d:
            r3 = r4
        L_0x011e:
            int r4 = r2.size()
            int r5 = r3.size()
            r6 = 33
            if (r4 != r5) goto L_0x0137
            java.lang.Object r4 = r3.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            char r4 = r4.charAt(r0)
            if (r4 == r6) goto L_0x0137
            return r7
        L_0x0137:
            java.lang.Object r4 = r3.get(r0)
            java.lang.String r4 = (java.lang.String) r4
            char r0 = r4.charAt(r0)
            if (r0 != r6) goto L_0x014d
            int r0 = r2.size()
            int r2 = r3.size()
        L_0x014b:
            int r0 = r0 - r2
            goto L_0x0157
        L_0x014d:
            int r0 = r2.size()
            int r2 = r3.size()
            int r2 = r2 + r1
            goto L_0x014b
        L_0x0157:
            java.util.List r13 = b(r13)
            I7.l r2 = new I7.l
            r2.<init>(r13, r1)
            if (r0 < 0) goto L_0x0172
            if (r0 != 0) goto L_0x0165
            goto L_0x016b
        L_0x0165:
            c8.b r13 = new c8.b
            r13.<init>(r2, r0)
            r2 = r13
        L_0x016b:
            java.lang.String r13 = "."
            java.lang.String r13 = c8.h.r(r2, r13)
            return r13
        L_0x0172:
            java.lang.String r13 = "Requested element count "
            java.lang.String r1 = " is less than zero."
            java.lang.String r13 = A1.c.g(r0, r13, r1)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L_0x0184:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to load "
            r13.<init>(r0)
            java.lang.Object r0 = r3.f670b
            java.lang.String r0 = (java.lang.String) r0
            r13.append(r0)
            java.lang.String r0 = " resource."
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: D8.b.a(java.lang.String):java.lang.String");
    }
}
