package M;

import B8.g;
import H0.w0;
import a.C0252a;
import android.content.res.Resources;
import android.os.Build;
import android.os.Trace;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final C0252a f3884a;

    /* renamed from: b  reason: collision with root package name */
    public static final w0 f3885b = new w0(16);

    static {
        Trace.beginSection(g.y("TypefaceCompat static init"));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            f3884a = new C0252a();
        } else if (i6 >= 28) {
            f3884a = new i();
        } else if (i6 >= 26) {
            f3884a = new i();
        } else if (i6 < 24 || h.f3893e == null) {
            f3884a = new C0252a();
        } else {
            f3884a = new C0252a();
        }
        Trace.endSection();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
        if (r9.equals(r12) == false) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface a(android.content.Context r16, L.d r17, android.content.res.Resources r18, int r19, java.lang.String r20, int r21, int r22, L.b r23, boolean r24) {
        /*
            r0 = r16
            r1 = r17
            r7 = r22
            r2 = r23
            r3 = 16
            r4 = 2
            r5 = 6
            r6 = 0
            r8 = 1
            boolean r9 = r1 instanceof L.g
            r10 = -3
            if (r9 == 0) goto L_0x01e2
            L.g r1 = (L.g) r1
            java.lang.String r9 = r1.f3649e
            r11 = 0
            if (r9 == 0) goto L_0x0034
            boolean r12 = r9.isEmpty()
            if (r12 == 0) goto L_0x0021
            goto L_0x0034
        L_0x0021:
            android.graphics.Typeface r9 = android.graphics.Typeface.create(r9, r6)
            android.graphics.Typeface r12 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface r12 = android.graphics.Typeface.create(r12, r6)
            if (r9 == 0) goto L_0x0034
            boolean r12 = r9.equals(r12)
            if (r12 != 0) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r9 = r11
        L_0x0035:
            if (r9 == 0) goto L_0x004b
            if (r2 == 0) goto L_0x004a
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            B5.d r1 = new B5.d
            r1.<init>((java.lang.Object) r2, (java.lang.Object) r9, (int) r5)
            r0.post(r1)
        L_0x004a:
            return r9
        L_0x004b:
            if (r24 == 0) goto L_0x0055
            int r5 = r1.f3648d
            if (r5 != 0) goto L_0x0053
        L_0x0051:
            r5 = 1
            goto L_0x0058
        L_0x0053:
            r5 = 0
            goto L_0x0058
        L_0x0055:
            if (r2 != 0) goto L_0x0053
            goto L_0x0051
        L_0x0058:
            r9 = -1
            if (r24 == 0) goto L_0x005e
            int r12 = r1.f3647c
            goto L_0x005f
        L_0x005e:
            r12 = -1
        L_0x005f:
            android.os.Handler r13 = new android.os.Handler
            android.os.Looper r14 = android.os.Looper.getMainLooper()
            r13.<init>(r14)
            K4.c r14 = new K4.c
            r15 = 9
            r14.<init>((int) r15)
            r14.f3545b = r2
            S.e r2 = r1.f3646b
            if (r2 == 0) goto L_0x0096
            S.e r1 = r1.f3645a
            java.lang.Object[] r15 = new java.lang.Object[r4]
            r15[r6] = r1
            r15[r8] = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r4)
            r2 = 0
        L_0x0083:
            if (r2 >= r4) goto L_0x0090
            r4 = r15[r2]
            java.util.Objects.requireNonNull(r4)
            r1.add(r4)
            int r2 = r2 + r8
            r4 = 2
            goto L_0x0083
        L_0x0090:
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
        L_0x0094:
            r4 = r1
            goto L_0x00ae
        L_0x0096:
            S.e r1 = r1.f3645a
            java.lang.Object[] r2 = new java.lang.Object[r8]
            r2[r6] = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r8)
            r2 = r2[r6]
            java.util.Objects.requireNonNull(r2)
            r1.add(r2)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            goto L_0x0094
        L_0x00ae:
            K5.h r15 = new K5.h
            H0.e r1 = new H0.e
            r1.<init>((android.os.Handler) r13)
            r2 = 23
            r15.<init>((java.lang.Object) r14, (java.lang.Object) r1, (int) r2)
            if (r5 == 0) goto L_0x016a
            int r2 = r4.size()
            if (r2 > r8) goto L_0x0162
            java.lang.Object r2 = r4.get(r6)
            r4 = r2
            S.e r4 = (S.e) r4
            H0.w0 r2 = S.i.f5247a
            java.lang.Object[] r2 = new java.lang.Object[r8]
            r2[r6] = r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r8)
            r2 = r2[r6]
            java.util.Objects.requireNonNull(r2)
            r5.add(r2)
            java.util.List r2 = java.util.Collections.unmodifiableList(r5)
            java.lang.String r2 = S.i.a(r7, r2)
            H0.w0 r5 = S.i.f5247a
            java.lang.Object r5 = r5.g(r2)
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5
            if (r5 == 0) goto L_0x00f9
            U3.a r0 = new U3.a
            r0.<init>((java.lang.Object) r14, (java.lang.Object) r5, (int) r3)
            r1.execute(r0)
            r11 = r5
            goto L_0x01dd
        L_0x00f9:
            if (r12 != r9) goto L_0x011b
            java.lang.Object[] r1 = new java.lang.Object[r8]
            r1[r6] = r4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r8)
            r1 = r1[r6]
            java.util.Objects.requireNonNull(r1)
            r3.add(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r3)
            S.h r0 = S.i.b(r2, r0, r1, r7)
            r15.z(r0)
            android.graphics.Typeface r11 = r0.f5245a
            goto L_0x01dd
        L_0x011b:
            S.f r8 = new S.f
            r6 = 0
            r1 = r8
            r3 = r16
            r5 = r22
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ThreadPoolExecutor r0 = S.i.f5248b     // Catch:{ InterruptedException -> 0x014f }
            java.util.concurrent.Future r0 = r0.submit(r8)     // Catch:{ InterruptedException -> 0x014f }
            long r1 = (long) r12
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ ExecutionException -> 0x013e, InterruptedException -> 0x013c, TimeoutException -> 0x0140 }
            java.lang.Object r0 = r0.get(r1, r3)     // Catch:{ ExecutionException -> 0x013e, InterruptedException -> 0x013c, TimeoutException -> 0x0140 }
            S.h r0 = (S.h) r0     // Catch:{ InterruptedException -> 0x014f }
            r15.z(r0)     // Catch:{ InterruptedException -> 0x014f }
            android.graphics.Typeface r11 = r0.f5245a     // Catch:{ InterruptedException -> 0x014f }
            goto L_0x01dd
        L_0x013c:
            r0 = move-exception
            goto L_0x0148
        L_0x013e:
            r0 = move-exception
            goto L_0x0149
        L_0x0140:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException     // Catch:{ InterruptedException -> 0x014f }
            java.lang.String r1 = "timeout"
            r0.<init>(r1)     // Catch:{ InterruptedException -> 0x014f }
            throw r0     // Catch:{ InterruptedException -> 0x014f }
        L_0x0148:
            throw r0     // Catch:{ InterruptedException -> 0x014f }
        L_0x0149:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ InterruptedException -> 0x014f }
            r1.<init>(r0)     // Catch:{ InterruptedException -> 0x014f }
            throw r1     // Catch:{ InterruptedException -> 0x014f }
        L_0x014f:
            A3.f r0 = new A3.f
            java.lang.Object r1 = r15.f3555b
            K4.c r1 = (K4.c) r1
            r2 = 3
            r0.<init>((java.lang.Object) r1, (int) r10, (int) r2)
            java.lang.Object r1 = r15.f3556c
            H0.e r1 = (H0.C0007e) r1
            r1.execute(r0)
            goto L_0x01dd
        L_0x0162:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Fallbacks with blocking fetches are not supported for performance reasons"
            r0.<init>(r1)
            throw r0
        L_0x016a:
            java.lang.String r9 = S.i.a(r7, r4)
            H0.w0 r2 = S.i.f5247a
            java.lang.Object r2 = r2.g(r9)
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2
            if (r2 == 0) goto L_0x0182
            U3.a r0 = new U3.a
            r0.<init>((java.lang.Object) r14, (java.lang.Object) r2, (int) r3)
            r1.execute(r0)
            r11 = r2
            goto L_0x01dd
        L_0x0182:
            S.g r1 = new S.g
            r1.<init>(r15, r6)
            java.lang.Object r3 = S.i.f5249c
            monitor-enter(r3)
            u.i r2 = S.i.f5250d     // Catch:{ all -> 0x0199 }
            java.lang.Object r5 = r2.get(r9)     // Catch:{ all -> 0x0199 }
            java.util.ArrayList r5 = (java.util.ArrayList) r5     // Catch:{ all -> 0x0199 }
            if (r5 == 0) goto L_0x019b
            r5.add(r1)     // Catch:{ all -> 0x0199 }
            monitor-exit(r3)     // Catch:{ all -> 0x0199 }
            goto L_0x01dd
        L_0x0199:
            r0 = move-exception
            goto L_0x01e0
        L_0x019b:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x0199 }
            r5.<init>()     // Catch:{ all -> 0x0199 }
            r5.add(r1)     // Catch:{ all -> 0x0199 }
            r2.put(r9, r5)     // Catch:{ all -> 0x0199 }
            monitor-exit(r3)     // Catch:{ all -> 0x0199 }
            S.f r10 = new S.f
            r6 = 1
            r1 = r10
            r2 = r9
            r3 = r16
            r5 = r22
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ThreadPoolExecutor r0 = S.i.f5248b
            S.g r1 = new S.g
            r1.<init>(r9, r8)
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L_0x01ca
            android.os.Handler r2 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r2.<init>(r3)
            goto L_0x01cf
        L_0x01ca:
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
        L_0x01cf:
            E2.j r3 = new E2.j
            r3.<init>()
            r3.f960b = r10
            r3.f961c = r1
            r3.f962d = r2
            r0.execute(r3)
        L_0x01dd:
            r4 = r18
            goto L_0x0205
        L_0x01e0:
            monitor-exit(r3)     // Catch:{ all -> 0x0199 }
            throw r0
        L_0x01e2:
            a.a r3 = f3884a
            L.e r1 = (L.e) r1
            r4 = r18
            android.graphics.Typeface r11 = r3.j(r0, r1, r4, r7)
            if (r2 == 0) goto L_0x0205
            if (r11 == 0) goto L_0x0202
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            B5.d r1 = new B5.d
            r1.<init>((java.lang.Object) r2, (java.lang.Object) r11, (int) r5)
            r0.post(r1)
            goto L_0x0205
        L_0x0202:
            r2.a(r10)
        L_0x0205:
            if (r11 == 0) goto L_0x0210
            H0.w0 r0 = f3885b
            java.lang.String r1 = b(r18, r19, r20, r21, r22)
            r0.k(r1, r11)
        L_0x0210:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: M.f.a(android.content.Context, L.d, android.content.res.Resources, int, java.lang.String, int, int, L.b, boolean):android.graphics.Typeface");
    }

    public static String b(Resources resources, int i6, String str, int i9, int i10) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i9 + '-' + i6 + '-' + i10;
    }
}
