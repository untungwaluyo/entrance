package I4;

import I2.C0075g;
import V.C0194d;
import a.C0252a;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import f3.C0939p;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u.e;
import u.i;

public final class D {

    /* renamed from: i  reason: collision with root package name */
    public static final long f2587i = TimeUnit.HOURS.toSeconds(8);
    public static final /* synthetic */ int j = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f2588a;

    /* renamed from: b  reason: collision with root package name */
    public final C0194d f2589b;

    /* renamed from: c  reason: collision with root package name */
    public final C0075g f2590c;

    /* renamed from: d  reason: collision with root package name */
    public final FirebaseMessaging f2591d;

    /* renamed from: e  reason: collision with root package name */
    public final e f2592e = new i(0);

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f2593f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2594g = false;

    /* renamed from: h  reason: collision with root package name */
    public final B f2595h;

    /* JADX WARNING: type inference failed for: r0v0, types: [u.i, u.e] */
    public D(FirebaseMessaging firebaseMessaging, C0194d dVar, B b9, C0075g gVar, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f2591d = firebaseMessaging;
        this.f2589b = dVar;
        this.f2595h = b9;
        this.f2590c = gVar;
        this.f2588a = context;
        this.f2593f = scheduledThreadPoolExecutor;
    }

    public static void a(C0939p pVar) {
        try {
            C0252a.f(pVar, 30, TimeUnit.SECONDS);
        } catch (ExecutionException e9) {
            Throwable cause = e9.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            } else if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else {
                throw new IOException(e9);
            }
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        }
    }

    public static void d() {
        if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
    }

    public final void b(String str) {
        String a3 = this.f2591d.a();
        C0075g gVar = this.f2590c;
        gVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        a(gVar.i(gVar.t(a3, "/topics/" + str, bundle)));
    }

    public final void c(String str) {
        String a3 = this.f2591d.a();
        C0075g gVar = this.f2590c;
        gVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str);
        bundle.putString("delete", "1");
        a(gVar.i(gVar.t(a3, "/topics/" + str, bundle)));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(I4.A r5) {
        /*
            r4 = this;
            u.e r0 = r4.f2592e
            monitor-enter(r0)
            java.lang.String r5 = r5.f2577c     // Catch:{ all -> 0x000f }
            u.e r1 = r4.f2592e     // Catch:{ all -> 0x000f }
            boolean r1 = r1.containsKey(r5)     // Catch:{ all -> 0x000f }
            if (r1 != 0) goto L_0x0011
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r5 = move-exception
            goto L_0x0032
        L_0x0011:
            u.e r1 = r4.f2592e     // Catch:{ all -> 0x000f }
            java.lang.Object r1 = r1.get(r5)     // Catch:{ all -> 0x000f }
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1     // Catch:{ all -> 0x000f }
            java.lang.Object r2 = r1.poll()     // Catch:{ all -> 0x000f }
            f3.j r2 = (f3.C0933j) r2     // Catch:{ all -> 0x000f }
            if (r2 == 0) goto L_0x0025
            r3 = 0
            r2.a(r3)     // Catch:{ all -> 0x000f }
        L_0x0025:
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x0030
            u.e r1 = r4.f2592e     // Catch:{ all -> 0x000f }
            r1.remove(r5)     // Catch:{ all -> 0x000f }
        L_0x0030:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            return
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x000f }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.D.e(I4.A):void");
    }

    public final synchronized void f(boolean z9) {
        this.f2594g = z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r3 = r0.f2576b;
        r4 = r3.hashCode();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (r4 == 83) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0020, code lost:
        if (r4 == 85) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0029, code lost:
        if (r3.equals("U") == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002b, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0035, code lost:
        if (r3.equals("S") == false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0037, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0039, code lost:
        r3 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003a, code lost:
        r4 = r0.f2575a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x003c, code lost:
        if (r3 == 0) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003e, code lost:
        if (r3 == 1) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0044, code lost:
        c(r4);
        d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x004b, code lost:
        b(r4);
        d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0064, code lost:
        if ("SERVICE_NOT_AVAILABLE".equals(r0.getMessage()) != false) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0083, code lost:
        if (r0.getMessage() != null) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0086, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0087, code lost:
        r0.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x008a, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g() {
        /*
            r6 = this;
        L_0x0000:
            monitor-enter(r6)
            I4.B r0 = r6.f2595h     // Catch:{ all -> 0x000f }
            I4.A r0 = r0.a()     // Catch:{ all -> 0x000f }
            r1 = 1
            if (r0 != 0) goto L_0x0012
            d()     // Catch:{ all -> 0x000f }
            monitor-exit(r6)     // Catch:{ all -> 0x000f }
            return r1
        L_0x000f:
            r0 = move-exception
            goto L_0x008b
        L_0x0012:
            monitor-exit(r6)     // Catch:{ all -> 0x000f }
            r2 = 0
            java.lang.String r3 = r0.f2576b     // Catch:{ IOException -> 0x002d }
            int r4 = r3.hashCode()     // Catch:{ IOException -> 0x002d }
            r5 = 83
            if (r4 == r5) goto L_0x002f
            r5 = 85
            if (r4 == r5) goto L_0x0023
            goto L_0x0039
        L_0x0023:
            java.lang.String r4 = "U"
            boolean r3 = r3.equals(r4)     // Catch:{ IOException -> 0x002d }
            if (r3 == 0) goto L_0x0039
            r3 = 1
            goto L_0x003a
        L_0x002d:
            r0 = move-exception
            goto L_0x005a
        L_0x002f:
            java.lang.String r4 = "S"
            boolean r3 = r3.equals(r4)     // Catch:{ IOException -> 0x002d }
            if (r3 == 0) goto L_0x0039
            r3 = 0
            goto L_0x003a
        L_0x0039:
            r3 = -1
        L_0x003a:
            java.lang.String r4 = r0.f2575a
            if (r3 == 0) goto L_0x004b
            if (r3 == r1) goto L_0x0044
            d()     // Catch:{ IOException -> 0x002d }
            goto L_0x0051
        L_0x0044:
            r6.c(r4)     // Catch:{ IOException -> 0x002d }
            d()     // Catch:{ IOException -> 0x002d }
            goto L_0x0051
        L_0x004b:
            r6.b(r4)     // Catch:{ IOException -> 0x002d }
            d()     // Catch:{ IOException -> 0x002d }
        L_0x0051:
            I4.B r1 = r6.f2595h
            r1.c(r0)
            r6.e(r0)
            goto L_0x0000
        L_0x005a:
            java.lang.String r1 = "SERVICE_NOT_AVAILABLE"
            java.lang.String r3 = r0.getMessage()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0087
            java.lang.String r1 = "INTERNAL_SERVER_ERROR"
            java.lang.String r3 = r0.getMessage()
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0087
            java.lang.String r1 = "TOO_MANY_SUBSCRIBERS"
            java.lang.String r3 = r0.getMessage()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x007f
            goto L_0x0087
        L_0x007f:
            java.lang.String r1 = r0.getMessage()
            if (r1 != 0) goto L_0x0086
            goto L_0x008a
        L_0x0086:
            throw r0
        L_0x0087:
            r0.getMessage()
        L_0x008a:
            return r2
        L_0x008b:
            monitor-exit(r6)     // Catch:{ all -> 0x000f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.D.g():boolean");
    }

    public final void h(long j5) {
        long min = Math.min(Math.max(30, 2 * j5), f2587i);
        this.f2593f.schedule(new F(this, this.f2588a, this.f2589b, min), j5, TimeUnit.SECONDS);
        f(true);
    }
}
