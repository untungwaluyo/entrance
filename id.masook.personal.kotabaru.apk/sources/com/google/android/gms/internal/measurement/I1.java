package com.google.android.gms.internal.measurement;

import H2.i;
import H2.k;
import V2.C0216a;
import V2.j;
import V2.l;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Trace;
import com.bumptech.glide.b;
import d2.g;
import f3.C0933j;
import java.util.ArrayList;
import w.C1807a;

public final class I1 implements k, j, g {

    /* renamed from: d  reason: collision with root package name */
    public static I1 f13253d;

    /* renamed from: a  reason: collision with root package name */
    public boolean f13254a;

    /* renamed from: b  reason: collision with root package name */
    public Object f13255b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f13256c;

    public I1() {
        this.f13254a = false;
        this.f13255b = null;
        this.f13256c = null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(8:2|3|(3:5|(1:7)(1:10)|11)|12|(2:18|19)|20|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0043 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.I1 c(android.content.Context r4) {
        /*
            java.lang.Class<com.google.android.gms.internal.measurement.I1> r0 = com.google.android.gms.internal.measurement.I1.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.I1 r1 = f13253d     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x001e
            java.lang.String r1 = "com.google.android.providers.gsf.permission.READ_GSERVICES"
            int r1 = l1.C1393f.c(r4, r1)     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x0017
            com.google.android.gms.internal.measurement.I1 r1 = new com.google.android.gms.internal.measurement.I1     // Catch:{ all -> 0x0015 }
            r1.<init>(r4)     // Catch:{ all -> 0x0015 }
            goto L_0x001c
        L_0x0015:
            r4 = move-exception
            goto L_0x004a
        L_0x0017:
            com.google.android.gms.internal.measurement.I1 r1 = new com.google.android.gms.internal.measurement.I1     // Catch:{ all -> 0x0015 }
            r1.<init>()     // Catch:{ all -> 0x0015 }
        L_0x001c:
            f13253d = r1     // Catch:{ all -> 0x0015 }
        L_0x001e:
            com.google.android.gms.internal.measurement.I1 r1 = f13253d     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0043
            java.lang.Object r2 = r1.f13256c     // Catch:{ all -> 0x0015 }
            com.google.android.gms.internal.measurement.H1 r2 = (com.google.android.gms.internal.measurement.H1) r2     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0043
            boolean r1 = r1.f13254a     // Catch:{ all -> 0x0015 }
            if (r1 != 0) goto L_0x0043
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch:{ SecurityException -> 0x0043 }
            android.net.Uri r1 = com.google.android.gms.internal.measurement.C0643z1.f13729a     // Catch:{ SecurityException -> 0x0043 }
            com.google.android.gms.internal.measurement.I1 r2 = f13253d     // Catch:{ SecurityException -> 0x0043 }
            java.lang.Object r2 = r2.f13256c     // Catch:{ SecurityException -> 0x0043 }
            com.google.android.gms.internal.measurement.H1 r2 = (com.google.android.gms.internal.measurement.H1) r2     // Catch:{ SecurityException -> 0x0043 }
            r3 = 1
            r4.registerContentObserver(r1, r3, r2)     // Catch:{ SecurityException -> 0x0043 }
            com.google.android.gms.internal.measurement.I1 r4 = f13253d     // Catch:{ SecurityException -> 0x0043 }
            r4.getClass()     // Catch:{ SecurityException -> 0x0043 }
            r4.f13254a = r3     // Catch:{ SecurityException -> 0x0043 }
        L_0x0043:
            com.google.android.gms.internal.measurement.I1 r4 = f13253d     // Catch:{ all -> 0x0015 }
            r4.getClass()     // Catch:{ all -> 0x0015 }
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            return r4
        L_0x004a:
            monitor-exit(r0)     // Catch:{ all -> 0x0015 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.I1.c(android.content.Context):com.google.android.gms.internal.measurement.I1");
    }

    public static synchronized void f() {
        Context context;
        synchronized (I1.class) {
            try {
                I1 i12 = f13253d;
                if (!(i12 == null || (context = (Context) i12.f13255b) == null || ((H1) i12.f13256c) == null || !i12.f13254a)) {
                    context.getContentResolver().unregisterContentObserver((H1) f13253d.f13256c);
                }
                f13253d = null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 111 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized H2.i a() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.Object r0 = r1.f13255b     // Catch:{ all -> 0x0009 }
            H2.i r0 = (H2.i) r0     // Catch:{ all -> 0x0009 }
            monitor-exit(r1)
            return r0
        L_0x0007:
            monitor-exit(r1)     // Catch:{ all -> 0x0009 }
            throw r0
        L_0x0009:
            r0 = move-exception
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.I1.a():H2.i");
    }

    public void b() {
        H2.g gVar;
        synchronized (this) {
            this.f13254a = false;
            gVar = (H2.g) ((i) this.f13255b).f1922b;
        }
        if (gVar != null) {
            ((C0216a) this.f13256c).b(gVar, 2441);
        }
    }

    public synchronized void d(i iVar) {
        i iVar2 = (i) this.f13255b;
        if (iVar2 != iVar) {
            iVar2.f1921a = null;
            iVar2.f1922b = null;
            this.f13255b = iVar;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:30|31) */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0073, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0074, code lost:
        android.os.Binder.restoreCallingIdentity(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0077, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0078, code lost:
        "Unable to read GServices for: ".concat(r9);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x0047 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:46:0x0065 */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[ExcHandler: IllegalStateException | NullPointerException | SecurityException (unused java.lang.Throwable), SYNTHETIC, Splitter:B:42:0x005b] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String e(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f13255b
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            if (r0 == 0) goto L_0x007d
            boolean r2 = com.google.android.gms.internal.measurement.D1.a()
            if (r2 == 0) goto L_0x005b
            boolean r2 = com.google.android.gms.internal.measurement.D1.f13218b
            r3 = 1
            if (r2 == 0) goto L_0x0013
            goto L_0x0056
        L_0x0013:
            java.lang.Class<com.google.android.gms.internal.measurement.D1> r2 = com.google.android.gms.internal.measurement.D1.class
            monitor-enter(r2)
            boolean r4 = com.google.android.gms.internal.measurement.D1.f13218b     // Catch:{ all -> 0x001c }
            if (r4 == 0) goto L_0x001e
            monitor-exit(r2)     // Catch:{ all -> 0x001c }
            goto L_0x0056
        L_0x001c:
            r9 = move-exception
            goto L_0x0059
        L_0x001e:
            r4 = 1
        L_0x001f:
            r5 = 2
            r6 = 0
            if (r4 > r5) goto L_0x004c
            android.os.UserManager r5 = com.google.android.gms.internal.measurement.D1.f13217a     // Catch:{ all -> 0x001c }
            if (r5 != 0) goto L_0x002f
            java.lang.Object r5 = r0.getSystemService(android.os.UserManager.class)     // Catch:{ all -> 0x001c }
            android.os.UserManager r5 = (android.os.UserManager) r5     // Catch:{ all -> 0x001c }
            com.google.android.gms.internal.measurement.D1.f13217a = r5     // Catch:{ all -> 0x001c }
        L_0x002f:
            android.os.UserManager r5 = com.google.android.gms.internal.measurement.D1.f13217a     // Catch:{ all -> 0x001c }
            if (r5 != 0) goto L_0x0035
            r6 = 1
            goto L_0x0050
        L_0x0035:
            boolean r7 = r5.isUserUnlocked()     // Catch:{ NullPointerException -> 0x0047 }
            if (r7 != 0) goto L_0x0045
            android.os.UserHandle r7 = android.os.Process.myUserHandle()     // Catch:{ NullPointerException -> 0x0047 }
            boolean r0 = r5.isUserRunning(r7)     // Catch:{ NullPointerException -> 0x0047 }
            if (r0 != 0) goto L_0x004c
        L_0x0045:
            r6 = 1
            goto L_0x004c
        L_0x0047:
            com.google.android.gms.internal.measurement.D1.f13217a = r1     // Catch:{ all -> 0x001c }
            int r4 = r4 + 1
            goto L_0x001f
        L_0x004c:
            if (r6 == 0) goto L_0x0050
            com.google.android.gms.internal.measurement.D1.f13217a = r1     // Catch:{ all -> 0x001c }
        L_0x0050:
            if (r6 == 0) goto L_0x0054
            com.google.android.gms.internal.measurement.D1.f13218b = r3     // Catch:{ all -> 0x001c }
        L_0x0054:
            monitor-exit(r2)     // Catch:{ all -> 0x001c }
            r3 = r6
        L_0x0056:
            if (r3 != 0) goto L_0x005b
            goto L_0x007d
        L_0x0059:
            monitor-exit(r2)     // Catch:{ all -> 0x001c }
            throw r9
        L_0x005b:
            com.google.android.gms.internal.measurement.t r0 = new com.google.android.gms.internal.measurement.t     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
            r0.<init>(r8, r9)     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
            java.lang.Object r0 = r0.a()     // Catch:{ SecurityException -> 0x0065, IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
            goto L_0x0070
        L_0x0065:
            long r2 = android.os.Binder.clearCallingIdentity()     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
            java.lang.Object r0 = r0.a()     // Catch:{ all -> 0x0073 }
            android.os.Binder.restoreCallingIdentity(r2)     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
        L_0x0070:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
            return r0
        L_0x0073:
            r0 = move-exception
            android.os.Binder.restoreCallingIdentity(r2)     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
            throw r0     // Catch:{ IllegalStateException | NullPointerException | SecurityException -> 0x0078 }
        L_0x0078:
            java.lang.String r0 = "Unable to read GServices for: "
            r0.concat(r9)
        L_0x007d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.I1.e(java.lang.String):java.lang.String");
    }

    public Object get() {
        if (!this.f13254a) {
            Trace.beginSection(B8.g.y("Glide registry"));
            this.f13254a = true;
            try {
                return C1807a.j((b) this.f13255b, (ArrayList) this.f13256c);
            } finally {
                this.f13254a = false;
                Trace.endSection();
            }
        } else {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
    }

    public void q(Object obj, Object obj2) {
        H2.g gVar;
        boolean z9;
        l lVar = (l) obj;
        C0933j jVar = (C0933j) obj2;
        synchronized (this) {
            gVar = (H2.g) ((i) this.f13255b).f1922b;
            z9 = this.f13254a;
            i iVar = (i) this.f13255b;
            iVar.f1921a = null;
            iVar.f1922b = null;
        }
        if (gVar == null) {
            jVar.a(Boolean.FALSE);
        } else {
            lVar.C(gVar, z9, jVar);
        }
    }

    public I1(C0216a aVar, i iVar) {
        this.f13256c = aVar;
        this.f13254a = true;
        this.f13255b = iVar;
    }

    public I1(Context context) {
        this.f13254a = false;
        this.f13255b = context;
        this.f13256c = new ContentObserver((Handler) null);
    }

    public I1(b bVar, ArrayList arrayList, O3.b bVar2) {
        this.f13255b = bVar;
        this.f13256c = arrayList;
    }
}
