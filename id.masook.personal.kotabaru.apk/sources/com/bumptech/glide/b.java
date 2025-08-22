package com.bumptech.glide;

import J1.n;
import K1.a;
import K1.f;
import L1.e;
import W1.l;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import b3.C;
import com.google.android.gms.internal.measurement.I1;
import d2.m;
import d4.C0846b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class b implements ComponentCallbacks2 {

    /* renamed from: h  reason: collision with root package name */
    public static volatile b f9215h;

    /* renamed from: i  reason: collision with root package name */
    public static volatile boolean f9216i;

    /* renamed from: a  reason: collision with root package name */
    public final a f9217a;

    /* renamed from: b  reason: collision with root package name */
    public final e f9218b;

    /* renamed from: c  reason: collision with root package name */
    public final e f9219c;

    /* renamed from: d  reason: collision with root package name */
    public final f f9220d;

    /* renamed from: e  reason: collision with root package name */
    public final l f9221e;

    /* renamed from: f  reason: collision with root package name */
    public final C0846b f9222f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f9223g = new ArrayList();

    public b(Context context, n nVar, e eVar, a aVar, f fVar, l lVar, C0846b bVar, C c9, u.e eVar2, List list, ArrayList arrayList, O3.b bVar2, f fVar2) {
        this.f9217a = aVar;
        this.f9220d = fVar;
        this.f9218b = eVar;
        this.f9221e = lVar;
        this.f9222f = bVar;
        this.f9219c = new e(context, fVar, new I1(this, arrayList, bVar2), new C0846b(18), c9, eVar2, list, nVar, fVar2);
    }

    /* JADX INFO: finally extract failed */
    public static b a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f9215h == null) {
            Context applicationContext = context.getApplicationContext();
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[]{Context.class}).newInstance(new Object[]{applicationContext.getApplicationContext()});
            } catch (ClassNotFoundException unused) {
                Log.isLoggable("Glide", 5);
                generatedAppGlideModule = null;
            } catch (InstantiationException e9) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e9);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            }
            synchronized (b.class) {
                if (f9215h == null) {
                    if (!f9216i) {
                        f9216i = true;
                        try {
                            b(context, generatedAppGlideModule);
                            f9216i = false;
                        } catch (Throwable th) {
                            f9216i = false;
                            throw th;
                        }
                    } else {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                }
            }
        }
        return f9215h;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: d2.j} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v3, resolved type: L1.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: L1.e} */
    /* JADX WARNING: type inference failed for: r2v6, types: [M1.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v5, types: [M1.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v1, types: [M1.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v7, types: [java.lang.Object, L1.g] */
    /* JADX WARNING: type inference failed for: r15v6, types: [M1.a, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v4, types: [u.e] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00e7 A[LOOP:3: B:40:0x00e1->B:42:0x00e7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x02ef  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(android.content.Context r32, com.bumptech.glide.GeneratedAppGlideModule r33) {
        /*
            u.e r9 = new u.e
            r0 = 0
            r9.<init>(r0)
            L8.h r1 = new L8.h
            r2 = 25
            r3 = 0
            r1.<init>((byte) r3, (int) r2)
            b3.C r8 = new b3.C
            r2 = 19
            r8.<init>(r2)
            android.content.Context r14 = r32.getApplicationContext()
            java.util.Collections.emptyList()
            java.lang.String r2 = "ManifestParser"
            r3 = 3
            android.util.Log.isLoggable(r2, r3)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r4 = 2
            android.content.pm.PackageManager r5 = r14.getPackageManager()     // Catch:{ NameNotFoundException -> 0x007f }
            java.lang.String r6 = r14.getPackageName()     // Catch:{ NameNotFoundException -> 0x007f }
            r7 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r6, r7)     // Catch:{ NameNotFoundException -> 0x007f }
            if (r5 == 0) goto L_0x007b
            android.os.Bundle r6 = r5.metaData     // Catch:{ NameNotFoundException -> 0x007f }
            if (r6 != 0) goto L_0x003d
            goto L_0x007b
        L_0x003d:
            boolean r6 = android.util.Log.isLoggable(r2, r4)     // Catch:{ NameNotFoundException -> 0x007f }
            if (r6 == 0) goto L_0x0048
            android.os.Bundle r6 = r5.metaData     // Catch:{ NameNotFoundException -> 0x007f }
            java.util.Objects.toString(r6)     // Catch:{ NameNotFoundException -> 0x007f }
        L_0x0048:
            android.os.Bundle r6 = r5.metaData     // Catch:{ NameNotFoundException -> 0x007f }
            java.util.Set r6 = r6.keySet()     // Catch:{ NameNotFoundException -> 0x007f }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ NameNotFoundException -> 0x007f }
        L_0x0052:
            boolean r7 = r6.hasNext()     // Catch:{ NameNotFoundException -> 0x007f }
            if (r7 == 0) goto L_0x0077
            java.lang.Object r7 = r6.next()     // Catch:{ NameNotFoundException -> 0x007f }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ NameNotFoundException -> 0x007f }
            java.lang.String r10 = "GlideModule"
            android.os.Bundle r12 = r5.metaData     // Catch:{ NameNotFoundException -> 0x007f }
            java.lang.Object r12 = r12.get(r7)     // Catch:{ NameNotFoundException -> 0x007f }
            boolean r10 = r10.equals(r12)     // Catch:{ NameNotFoundException -> 0x007f }
            if (r10 == 0) goto L_0x0052
            com.bumptech.glide.integration.okhttp3.OkHttpGlideModule r7 = Q2.e.v(r7)     // Catch:{ NameNotFoundException -> 0x007f }
            r11.add(r7)     // Catch:{ NameNotFoundException -> 0x007f }
            android.util.Log.isLoggable(r2, r3)     // Catch:{ NameNotFoundException -> 0x007f }
            goto L_0x0052
        L_0x0077:
            android.util.Log.isLoggable(r2, r3)     // Catch:{ NameNotFoundException -> 0x007f }
            goto L_0x0083
        L_0x007b:
            android.util.Log.isLoggable(r2, r3)     // Catch:{ NameNotFoundException -> 0x007f }
            goto L_0x0083
        L_0x007f:
            r5 = 6
            android.util.Log.isLoggable(r2, r5)
        L_0x0083:
            java.lang.String r2 = "Glide"
            if (r33 == 0) goto L_0x00bf
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x00bf
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.Iterator r6 = r11.iterator()
        L_0x009b:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x00bf
            java.lang.Object r7 = r6.next()
            com.bumptech.glide.integration.okhttp3.OkHttpGlideModule r7 = (com.bumptech.glide.integration.okhttp3.OkHttpGlideModule) r7
            java.lang.Class r10 = r7.getClass()
            boolean r10 = r5.contains(r10)
            if (r10 != 0) goto L_0x00b2
            goto L_0x009b
        L_0x00b2:
            boolean r10 = android.util.Log.isLoggable(r2, r3)
            if (r10 == 0) goto L_0x00bb
            r7.toString()
        L_0x00bb:
            r6.remove()
            goto L_0x009b
        L_0x00bf:
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L_0x00dd
            java.util.Iterator r2 = r11.iterator()
        L_0x00c9:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00dd
            java.lang.Object r3 = r2.next()
            com.bumptech.glide.integration.okhttp3.OkHttpGlideModule r3 = (com.bumptech.glide.integration.okhttp3.OkHttpGlideModule) r3
            java.lang.Class r3 = r3.getClass()
            r3.toString()
            goto L_0x00c9
        L_0x00dd:
            java.util.Iterator r2 = r11.iterator()
        L_0x00e1:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00f1
            java.lang.Object r3 = r2.next()
            com.bumptech.glide.integration.okhttp3.OkHttpGlideModule r3 = (com.bumptech.glide.integration.okhttp3.OkHttpGlideModule) r3
            r3.getClass()
            goto L_0x00e1
        L_0x00f1:
            M1.a r2 = new M1.a
            r2.<init>()
            int r3 = M1.d.f3910c
            r5 = 4
            if (r3 != 0) goto L_0x0109
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            int r3 = r3.availableProcessors()
            int r3 = java.lang.Math.min(r5, r3)
            M1.d.f3910c = r3
        L_0x0109:
            int r17 = M1.d.f3910c
            java.lang.String r3 = "source"
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            if (r6 != 0) goto L_0x02ef
            java.util.concurrent.ThreadPoolExecutor r6 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r21 = new java.util.concurrent.PriorityBlockingQueue
            r21.<init>()
            M1.b r10 = new M1.b
            r10.<init>(r2, r3, r0)
            r18 = 0
            r15 = r6
            r16 = r17
            r20 = r7
            r22 = r10
            r15.<init>(r16, r17, r18, r20, r21, r22)
            M1.d r2 = new M1.d
            r2.<init>(r6)
            M1.a r3 = new M1.a
            r3.<init>()
            java.lang.String r6 = "disk-cache"
            boolean r10 = android.text.TextUtils.isEmpty(r6)
            if (r10 != 0) goto L_0x02e7
            java.util.concurrent.ThreadPoolExecutor r10 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.PriorityBlockingQueue r24 = new java.util.concurrent.PriorityBlockingQueue
            r24.<init>()
            M1.b r12 = new M1.b
            r13 = 1
            r12.<init>(r3, r6, r13)
            r21 = 0
            r18 = r10
            r19 = r13
            r20 = r13
            r23 = r7
            r25 = r12
            r18.<init>(r19, r20, r21, r23, r24, r25)
            M1.d r3 = new M1.d
            r3.<init>(r10)
            int r6 = M1.d.f3910c
            if (r6 != 0) goto L_0x0172
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
            int r6 = r6.availableProcessors()
            int r6 = java.lang.Math.min(r5, r6)
            M1.d.f3910c = r6
        L_0x0172:
            int r6 = M1.d.f3910c
            r10 = 1
            if (r6 < r5) goto L_0x017a
            r20 = 2
            goto L_0x017c
        L_0x017a:
            r20 = 1
        L_0x017c:
            M1.a r4 = new M1.a
            r4.<init>()
            java.lang.String r5 = "animation"
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L_0x02df
            java.util.concurrent.ThreadPoolExecutor r6 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.PriorityBlockingQueue r24 = new java.util.concurrent.PriorityBlockingQueue
            r24.<init>()
            M1.b r12 = new M1.b
            r12.<init>(r4, r5, r10)
            r21 = 0
            r18 = r6
            r19 = r20
            r23 = r7
            r25 = r12
            r18.<init>(r19, r20, r21, r23, r24, r25)
            M1.d r4 = new M1.d
            r4.<init>(r6)
            L1.f r5 = new L1.f
            r5.<init>(r14)
            L1.g r6 = new L1.g
            r6.<init>()
            android.content.Context r10 = r5.f3696a
            android.app.ActivityManager r12 = r5.f3697b
            boolean r13 = r12.isLowRamDevice()
            if (r13 == 0) goto L_0x01be
            r13 = 2097152(0x200000, float:2.938736E-39)
            goto L_0x01c0
        L_0x01be:
            r13 = 4194304(0x400000, float:5.877472E-39)
        L_0x01c0:
            r6.f3702c = r13
            int r15 = r12.getMemoryClass()
            r16 = 1048576(0x100000, float:1.469368E-39)
            int r15 = r15 * r16
            boolean r16 = r12.isLowRamDevice()
            float r15 = (float) r15
            if (r16 == 0) goto L_0x01d5
            r16 = 1051260355(0x3ea8f5c3, float:0.33)
            goto L_0x01d8
        L_0x01d5:
            r16 = 1053609165(0x3ecccccd, float:0.4)
        L_0x01d8:
            float r15 = r15 * r16
            int r15 = java.lang.Math.round(r15)
            y1.e r0 = r5.f3698c
            java.lang.Object r0 = r0.f24377b
            android.util.DisplayMetrics r0 = (android.util.DisplayMetrics) r0
            r32 = r11
            int r11 = r0.widthPixels
            int r0 = r0.heightPixels
            int r11 = r11 * r0
            int r11 = r11 * 4
            float r0 = (float) r11
            float r5 = r5.f3699d
            float r11 = r0 * r5
            int r11 = java.lang.Math.round(r11)
            r17 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r17
            int r0 = java.lang.Math.round(r0)
            r29 = r9
            int r9 = r15 - r13
            r30 = r8
            int r8 = r0 + r11
            if (r8 > r9) goto L_0x020e
            r6.f3701b = r0
            r6.f3700a = r11
            goto L_0x0222
        L_0x020e:
            float r0 = (float) r9
            float r8 = r5 + r17
            float r0 = r0 / r8
            float r17 = r17 * r0
            int r8 = java.lang.Math.round(r17)
            r6.f3701b = r8
            float r0 = r0 * r5
            int r0 = java.lang.Math.round(r0)
            r6.f3700a = r0
        L_0x0222:
            java.lang.String r0 = "MemorySizeCalculator"
            r5 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r5)
            if (r0 == 0) goto L_0x0245
            int r0 = r6.f3701b
            long r8 = (long) r0
            android.text.format.Formatter.formatFileSize(r10, r8)
            int r0 = r6.f3700a
            long r8 = (long) r0
            android.text.format.Formatter.formatFileSize(r10, r8)
            long r8 = (long) r13
            android.text.format.Formatter.formatFileSize(r10, r8)
            long r8 = (long) r15
            android.text.format.Formatter.formatFileSize(r10, r8)
            r12.getMemoryClass()
            r12.isLowRamDevice()
        L_0x0245:
            d4.b r8 = new d4.b
            r0 = 15
            r8.<init>((int) r0)
            int r0 = r6.f3700a
            if (r0 <= 0) goto L_0x0257
            K1.g r5 = new K1.g
            long r9 = (long) r0
            r5.<init>(r9)
            goto L_0x025f
        L_0x0257:
            F3.e r0 = new F3.e
            r5 = 8
            r0.<init>((int) r5)
            r5 = r0
        L_0x025f:
            K1.f r9 = new K1.f
            int r0 = r6.f3702c
            r9.<init>(r0)
            L1.e r10 = new L1.e
            int r0 = r6.f3701b
            long r11 = (long) r0
            r10.<init>(r11)
            y1.d r0 = new y1.d
            r0.<init>((android.content.Context) r14)
            J1.n r6 = new J1.n
            M1.d r11 = new M1.d
            java.util.concurrent.ThreadPoolExecutor r12 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.SynchronousQueue r24 = new java.util.concurrent.SynchronousQueue
            r24.<init>()
            M1.b r13 = new M1.b
            M1.a r15 = new M1.a
            r15.<init>()
            r17 = r8
            java.lang.String r8 = "source-unlimited"
            r31 = r9
            r9 = 0
            r13.<init>(r15, r8, r9)
            long r21 = M1.d.f3909b
            r19 = 0
            r20 = 2147483647(0x7fffffff, float:NaN)
            r18 = r12
            r23 = r7
            r25 = r13
            r18.<init>(r19, r20, r21, r23, r24, r25)
            r11.<init>(r12)
            r22 = r6
            r23 = r10
            r24 = r0
            r25 = r3
            r26 = r2
            r27 = r11
            r28 = r4
            r22.<init>(r23, r24, r25, r26, r27, r28)
            java.util.List r11 = java.util.Collections.emptyList()
            com.bumptech.glide.f r13 = new com.bumptech.glide.f
            r13.<init>((L8.h) r1)
            W1.l r7 = new W1.l
            r7.<init>()
            com.bumptech.glide.b r15 = new com.bumptech.glide.b
            r0 = r15
            r1 = r14
            r2 = r6
            r3 = r10
            r4 = r5
            r5 = r31
            r6 = r7
            r7 = r17
            r8 = r30
            r9 = r29
            r10 = r11
            r11 = r32
            r12 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r14.registerComponentCallbacks(r15)
            f9215h = r15
            return
        L_0x02df:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: animation"
            r0.<init>(r1)
            throw r0
        L_0x02e7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: disk-cache"
            r0.<init>(r1)
            throw r0
        L_0x02ef:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: source"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.b.b(android.content.Context, com.bumptech.glide.GeneratedAppGlideModule):void");
    }

    public static m d(Context context) {
        d2.f.c(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).f9221e.b(context);
    }

    public final void c(m mVar) {
        synchronized (this.f9223g) {
            try {
                if (this.f9223g.contains(mVar)) {
                    this.f9223g.remove(mVar);
                } else {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
    }

    public final void onLowMemory() {
        m.a();
        this.f9218b.e(0);
        this.f9217a.k();
        this.f9220d.a();
    }

    public final void onTrimMemory(int i6) {
        m.a();
        synchronized (this.f9223g) {
            try {
                Iterator it = this.f9223g.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).getClass();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f9218b.f(i6);
        this.f9217a.i(i6);
        this.f9220d.i(i6);
    }
}
