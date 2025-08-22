package com.google.android.gms.internal.measurement;

import Z.a;
import android.content.ContentResolver;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import u.C1749d;
import u.e;
import u.i;

public final class F1 {

    /* renamed from: h  reason: collision with root package name */
    public static final e f13227h = new i(0);

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f13228i = {"key", "value"};

    /* renamed from: a  reason: collision with root package name */
    public final ContentResolver f13229a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f13230b;

    /* renamed from: c  reason: collision with root package name */
    public final Runnable f13231c;

    /* renamed from: d  reason: collision with root package name */
    public final a f13232d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f13233e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public volatile Map f13234f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f13235g = new ArrayList();

    public F1(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        contentResolver.getClass();
        uri.getClass();
        this.f13229a = contentResolver;
        this.f13230b = uri;
        this.f13231c = runnable;
        this.f13232d = new a(this);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:2|3|(5:5|6|7|8|10)|12|13) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x001f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.F1 a(android.content.ContentResolver r4, android.net.Uri r5, java.lang.Runnable r6) {
        /*
            java.lang.Class<com.google.android.gms.internal.measurement.F1> r0 = com.google.android.gms.internal.measurement.F1.class
            monitor-enter(r0)
            u.e r1 = f13227h     // Catch:{ all -> 0x001c }
            java.lang.Object r2 = r1.get(r5)     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.measurement.F1 r2 = (com.google.android.gms.internal.measurement.F1) r2     // Catch:{ all -> 0x001c }
            if (r2 != 0) goto L_0x001f
            com.google.android.gms.internal.measurement.F1 r3 = new com.google.android.gms.internal.measurement.F1     // Catch:{ SecurityException -> 0x001f }
            r3.<init>(r4, r5, r6)     // Catch:{ SecurityException -> 0x001f }
            Z.a r6 = r3.f13232d     // Catch:{ SecurityException -> 0x001e }
            r2 = 0
            r4.registerContentObserver(r5, r2, r6)     // Catch:{ SecurityException -> 0x001e }
            r1.put(r5, r3)     // Catch:{ SecurityException -> 0x001e }
            goto L_0x001e
        L_0x001c:
            r4 = move-exception
            goto L_0x0021
        L_0x001e:
            r2 = r3
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            return r2
        L_0x0021:
            monitor-exit(r0)     // Catch:{ all -> 0x001c }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F1.a(android.content.ContentResolver, android.net.Uri, java.lang.Runnable):com.google.android.gms.internal.measurement.F1");
    }

    public static synchronized void c() {
        synchronized (F1.class) {
            try {
                e eVar = f13227h;
                Iterator it = ((C1749d) eVar.values()).iterator();
                while (it.hasNext()) {
                    F1 f12 = (F1) it.next();
                    f12.f13229a.unregisterContentObserver(f12.f13232d);
                }
                eVar.clear();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:12|13|14|15|16|17) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r3 = android.os.Binder.clearCallingIdentity();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        r2 = r2.f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        android.os.Binder.restoreCallingIdentity(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x002e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        android.os.Binder.restoreCallingIdentity(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0032, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r2 = java.util.Collections.emptyMap();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x003c, code lost:
        android.os.StrictMode.setThreadPolicy(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x003f, code lost:
        throw r2;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0019 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0033 */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0033 A[SYNTHETIC, Splitter:B:27:0x0033] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.Map b() {
        /*
            r5 = this;
            java.util.Map r0 = r5.f13234f
            if (r0 != 0) goto L_0x0044
            java.lang.Object r1 = r5.f13233e
            monitor-enter(r1)
            java.util.Map r0 = r5.f13234f     // Catch:{ all -> 0x002a }
            if (r0 != 0) goto L_0x0040
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.allowThreadDiskReads()     // Catch:{ all -> 0x002a }
            com.google.android.gms.internal.measurement.v2 r2 = new com.google.android.gms.internal.measurement.v2     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
            r2.<init>((java.lang.Object) r5)     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
            java.lang.Object r2 = r2.f()     // Catch:{ SecurityException -> 0x0019, SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
            goto L_0x0024
        L_0x0019:
            long r3 = android.os.Binder.clearCallingIdentity()     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
            java.lang.Object r2 = r2.f()     // Catch:{ all -> 0x002e }
            android.os.Binder.restoreCallingIdentity(r3)     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
        L_0x0024:
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
        L_0x0026:
            android.os.StrictMode.setThreadPolicy(r0)     // Catch:{ all -> 0x002a }
            goto L_0x0038
        L_0x002a:
            r0 = move-exception
            goto L_0x0042
        L_0x002c:
            r2 = move-exception
            goto L_0x003c
        L_0x002e:
            r2 = move-exception
            android.os.Binder.restoreCallingIdentity(r3)     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
            throw r2     // Catch:{ SQLiteException | IllegalStateException | SecurityException -> 0x0033 }
        L_0x0033:
            java.util.Map r2 = java.util.Collections.emptyMap()     // Catch:{ all -> 0x002c }
            goto L_0x0026
        L_0x0038:
            r5.f13234f = r2     // Catch:{ all -> 0x002a }
            r0 = r2
            goto L_0x0040
        L_0x003c:
            android.os.StrictMode.setThreadPolicy(r0)     // Catch:{ all -> 0x002a }
            throw r2     // Catch:{ all -> 0x002a }
        L_0x0040:
            monitor-exit(r1)     // Catch:{ all -> 0x002a }
            goto L_0x0044
        L_0x0042:
            monitor-exit(r1)     // Catch:{ all -> 0x002a }
            throw r0
        L_0x0044:
            if (r0 == 0) goto L_0x0047
            return r0
        L_0x0047:
            java.util.Map r0 = java.util.Collections.emptyMap()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.F1.b():java.util.Map");
    }
}
