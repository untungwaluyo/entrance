package com.google.android.gms.internal.measurement;

import J1.C;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class N1 {

    /* renamed from: g  reason: collision with root package name */
    public static final Object f13295g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public static volatile E1 f13296h;

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicInteger f13297i = new AtomicInteger();

    /* renamed from: a  reason: collision with root package name */
    public final C f13298a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13299b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f13300c;

    /* renamed from: d  reason: collision with root package name */
    public volatile int f13301d = -1;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f13302e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f13303f;

    static {
        new AtomicReference();
    }

    public /* synthetic */ N1(C c9, String str, Object obj, int i6) {
        this.f13303f = i6;
        if (((Uri) c9.f2957b) != null) {
            this.f13298a = c9;
            this.f13299b = str;
            this.f13300c = obj;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public final Object a(Object obj) {
        switch (this.f13303f) {
            case 0:
                if (obj instanceof Long) {
                    return (Long) obj;
                }
                if (obj instanceof String) {
                    try {
                        return Long.valueOf(Long.parseLong((String) obj));
                    } catch (NumberFormatException unused) {
                    }
                }
                new StringBuilder(this.f13299b.length() + 25 + obj.toString().length());
                return null;
            case 1:
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (C0643z1.f13730b.matcher(str).matches()) {
                        return Boolean.TRUE;
                    }
                    if (C0643z1.f13731c.matcher(str).matches()) {
                        return Boolean.FALSE;
                    }
                }
                new StringBuilder(this.f13299b.length() + 28 + obj.toString().length());
                return null;
            case 2:
                if (obj instanceof Double) {
                    return (Double) obj;
                }
                if (obj instanceof Float) {
                    return Double.valueOf(((Float) obj).doubleValue());
                }
                if (obj instanceof String) {
                    try {
                        return Double.valueOf(Double.parseDouble((String) obj));
                    } catch (NumberFormatException unused2) {
                    }
                }
                new StringBuilder(this.f13299b.length() + 27 + obj.toString().length());
                return null;
            default:
                if (obj instanceof String) {
                    return (String) obj;
                }
                return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005b A[Catch:{ all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005d A[Catch:{ all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0062 A[Catch:{ all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0098 A[Catch:{ all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0099 A[Catch:{ all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00bb A[Catch:{ all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00cc A[Catch:{ all -> 0x0055 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b() {
        /*
            r9 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = f13297i
            int r0 = r0.get()
            int r1 = r9.f13301d
            if (r1 >= r0) goto L_0x00d6
            monitor-enter(r9)
            int r1 = r9.f13301d     // Catch:{ all -> 0x0055 }
            if (r1 >= r0) goto L_0x00d2
            com.google.android.gms.internal.measurement.E1 r1 = f13296h     // Catch:{ all -> 0x0055 }
            S3.a r2 = S3.a.f5276a     // Catch:{ all -> 0x0055 }
            r3 = 0
            if (r1 == 0) goto L_0x0058
            S3.d r2 = r1.f13224b     // Catch:{ all -> 0x0055 }
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x0055 }
            S3.b r2 = (S3.b) r2     // Catch:{ all -> 0x0055 }
            boolean r4 = r2.b()     // Catch:{ all -> 0x0055 }
            if (r4 == 0) goto L_0x0058
            java.lang.Object r4 = r2.a()     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.measurement.G1 r4 = (com.google.android.gms.internal.measurement.G1) r4     // Catch:{ all -> 0x0055 }
            J1.C r5 = r9.f13298a     // Catch:{ all -> 0x0055 }
            java.lang.Object r5 = r5.f2957b     // Catch:{ all -> 0x0055 }
            android.net.Uri r5 = (android.net.Uri) r5     // Catch:{ all -> 0x0055 }
            java.lang.String r6 = r9.f13299b     // Catch:{ all -> 0x0055 }
            if (r5 == 0) goto L_0x0041
            u.i r4 = r4.f13242a     // Catch:{ all -> 0x0055 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0055 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x0055 }
            u.i r4 = (u.i) r4     // Catch:{ all -> 0x0055 }
            goto L_0x0045
        L_0x0041:
            r4.getClass()     // Catch:{ all -> 0x0055 }
            r4 = r3
        L_0x0045:
            if (r4 != 0) goto L_0x0048
            goto L_0x0058
        L_0x0048:
            java.lang.String r5 = ""
            java.lang.String r5 = r5.concat(r6)     // Catch:{ all -> 0x0055 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x0055 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0055 }
            goto L_0x0059
        L_0x0055:
            r0 = move-exception
            goto L_0x00d4
        L_0x0058:
            r4 = r3
        L_0x0059:
            if (r1 == 0) goto L_0x005d
            r5 = 1
            goto L_0x005e
        L_0x005d:
            r5 = 0
        L_0x005e:
            java.lang.String r6 = "Must call PhenotypeFlagInitializer.maybeInit() first"
            if (r5 == 0) goto L_0x00cc
            J1.C r5 = r9.f13298a     // Catch:{ all -> 0x0055 }
            java.lang.Object r6 = r5.f2957b     // Catch:{ all -> 0x0055 }
            android.net.Uri r6 = (android.net.Uri) r6     // Catch:{ all -> 0x0055 }
            if (r6 == 0) goto L_0x00c9
            android.content.Context r7 = r1.f13223a     // Catch:{ all -> 0x0055 }
            boolean r7 = com.google.android.gms.internal.measurement.K1.a(r7, r6)     // Catch:{ all -> 0x0055 }
            if (r7 == 0) goto L_0x007f
            android.content.Context r7 = r1.f13223a     // Catch:{ all -> 0x0055 }
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.measurement.O1 r8 = com.google.android.gms.internal.measurement.O1.f13305a     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.measurement.F1 r6 = com.google.android.gms.internal.measurement.F1.a(r7, r6, r8)     // Catch:{ all -> 0x0055 }
            goto L_0x0080
        L_0x007f:
            r6 = r3
        L_0x0080:
            if (r6 == 0) goto L_0x0095
            java.lang.String r7 = r9.f13299b     // Catch:{ all -> 0x0055 }
            java.util.Map r6 = r6.b()     // Catch:{ all -> 0x0055 }
            java.lang.Object r6 = r6.get(r7)     // Catch:{ all -> 0x0055 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0055 }
            if (r6 == 0) goto L_0x0095
            java.lang.Object r6 = r9.a(r6)     // Catch:{ all -> 0x0055 }
            goto L_0x0096
        L_0x0095:
            r6 = r3
        L_0x0096:
            if (r6 == 0) goto L_0x0099
            goto L_0x00b5
        L_0x0099:
            boolean r5 = r5.f2956a     // Catch:{ all -> 0x0055 }
            if (r5 != 0) goto L_0x00af
            android.content.Context r1 = r1.f13223a     // Catch:{ all -> 0x0055 }
            com.google.android.gms.internal.measurement.I1 r1 = com.google.android.gms.internal.measurement.I1.c(r1)     // Catch:{ all -> 0x0055 }
            java.lang.String r5 = r9.f13299b     // Catch:{ all -> 0x0055 }
            java.lang.String r1 = r1.e(r5)     // Catch:{ all -> 0x0055 }
            if (r1 == 0) goto L_0x00af
            java.lang.Object r3 = r9.a(r1)     // Catch:{ all -> 0x0055 }
        L_0x00af:
            if (r3 != 0) goto L_0x00b4
            java.lang.Object r6 = r9.f13300c     // Catch:{ all -> 0x0055 }
            goto L_0x00b5
        L_0x00b4:
            r6 = r3
        L_0x00b5:
            boolean r1 = r2.b()     // Catch:{ all -> 0x0055 }
            if (r1 == 0) goto L_0x00c4
            if (r4 != 0) goto L_0x00c0
            java.lang.Object r6 = r9.f13300c     // Catch:{ all -> 0x0055 }
            goto L_0x00c4
        L_0x00c0:
            java.lang.Object r6 = r9.a(r4)     // Catch:{ all -> 0x0055 }
        L_0x00c4:
            r9.f13302e = r6     // Catch:{ all -> 0x0055 }
            r9.f13301d = r0     // Catch:{ all -> 0x0055 }
            goto L_0x00d2
        L_0x00c9:
            android.content.Context r0 = r1.f13223a     // Catch:{ all -> 0x0055 }
            throw r3     // Catch:{ all -> 0x0055 }
        L_0x00cc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0055 }
            r0.<init>(r6)     // Catch:{ all -> 0x0055 }
            throw r0     // Catch:{ all -> 0x0055 }
        L_0x00d2:
            monitor-exit(r9)     // Catch:{ all -> 0x0055 }
            goto L_0x00d6
        L_0x00d4:
            monitor-exit(r9)     // Catch:{ all -> 0x0055 }
            throw r0
        L_0x00d6:
            java.lang.Object r0 = r9.f13302e
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.N1.b():java.lang.Object");
    }
}
