package h4;

import e4.C0870b;
import g6.C1000p;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
import y1.C1867d;

public final class t implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final C1867d f17011a;

    /* renamed from: b  reason: collision with root package name */
    public final C1000p f17012b;

    /* renamed from: c  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f17013c;

    /* renamed from: d  reason: collision with root package name */
    public final C0870b f17014d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f17015e = new AtomicBoolean(false);

    public t(C1867d dVar, C1000p pVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C0870b bVar) {
        this.f17011a = dVar;
        this.f17012b = pVar;
        this.f17013c = uncaughtExceptionHandler;
        this.f17014d = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void uncaughtException(java.lang.Thread r9, java.lang.Throwable r10) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f17015e
            r1 = 1
            r0.set(r1)
            java.lang.Thread$UncaughtExceptionHandler r2 = r8.f17013c
            r3 = 3
            java.lang.String r4 = "FirebaseCrashlytics"
            r5 = 0
            if (r9 != 0) goto L_0x000f
            goto L_0x001d
        L_0x000f:
            if (r10 != 0) goto L_0x0012
            goto L_0x001d
        L_0x0012:
            e4.b r6 = r8.f17014d     // Catch:{ Exception -> 0x0021, all -> 0x003d }
            boolean r6 = r6.b()     // Catch:{ Exception -> 0x0021, all -> 0x003d }
            if (r6 == 0) goto L_0x0023
            android.util.Log.isLoggable(r4, r3)     // Catch:{ Exception -> 0x0021, all -> 0x003d }
        L_0x001d:
            android.util.Log.isLoggable(r4, r3)     // Catch:{ Exception -> 0x0021, all -> 0x003d }
            goto L_0x002a
        L_0x0021:
            goto L_0x0051
        L_0x0023:
            y1.d r6 = r8.f17011a     // Catch:{ Exception -> 0x0021, all -> 0x003d }
            g6.p r7 = r8.f17012b     // Catch:{ Exception -> 0x0021, all -> 0x003d }
            r6.B(r7, r9, r10)     // Catch:{ Exception -> 0x0021, all -> 0x003d }
        L_0x002a:
            if (r2 == 0) goto L_0x0033
            android.util.Log.isLoggable(r4, r3)
        L_0x002f:
            r2.uncaughtException(r9, r10)
            goto L_0x0039
        L_0x0033:
            android.util.Log.isLoggable(r4, r3)
        L_0x0036:
            java.lang.System.exit(r1)
        L_0x0039:
            r0.set(r5)
            goto L_0x005b
        L_0x003d:
            r6 = move-exception
            if (r2 == 0) goto L_0x0047
            android.util.Log.isLoggable(r4, r3)
            r2.uncaughtException(r9, r10)
            goto L_0x004d
        L_0x0047:
            android.util.Log.isLoggable(r4, r3)
            java.lang.System.exit(r1)
        L_0x004d:
            r0.set(r5)
            throw r6
        L_0x0051:
            if (r2 == 0) goto L_0x0057
            android.util.Log.isLoggable(r4, r3)
            goto L_0x002f
        L_0x0057:
            android.util.Log.isLoggable(r4, r3)
            goto L_0x0036
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.t.uncaughtException(java.lang.Thread, java.lang.Throwable):void");
    }
}
