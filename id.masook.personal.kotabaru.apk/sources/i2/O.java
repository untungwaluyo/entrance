package I2;

import L2.a;
import S2.e;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

public final class O {

    /* renamed from: g  reason: collision with root package name */
    public static final Object f2464g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public static O f2465h;

    /* renamed from: i  reason: collision with root package name */
    public static HandlerThread f2466i;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2467a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final Context f2468b;

    /* renamed from: c  reason: collision with root package name */
    public volatile e f2469c;

    /* renamed from: d  reason: collision with root package name */
    public final a f2470d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2471e;

    /* renamed from: f  reason: collision with root package name */
    public final long f2472f;

    /* JADX WARNING: type inference failed for: r2v2, types: [S2.e, android.os.Handler] */
    public O(Context context, Looper looper) {
        N n5 = new N(this);
        this.f2468b = context.getApplicationContext();
        ? handler = new Handler(looper, n5);
        Looper.getMainLooper();
        this.f2469c = handler;
        this.f2470d = a.b();
        this.f2471e = 5000;
        this.f2472f = 300000;
    }

    public static O a(Context context) {
        synchronized (f2464g) {
            try {
                if (f2465h == null) {
                    f2465h = new O(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f2465h;
    }

    public static HandlerThread b() {
        synchronized (f2464g) {
            try {
                HandlerThread handlerThread = f2466i;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f2466i = handlerThread2;
                handlerThread2.start();
                HandlerThread handlerThread3 = f2466i;
                return handlerThread3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0062, code lost:
        return r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final F2.b c(I2.L r7, I2.H r8, java.lang.String r9, java.util.concurrent.Executor r10) {
        /*
            r6 = this;
            java.lang.String r0 = "Trying to bind a GmsServiceConnection that was already connected before.  config="
            java.util.HashMap r1 = r6.f2467a
            monitor-enter(r1)
            java.util.HashMap r2 = r6.f2467a     // Catch:{ all -> 0x0027 }
            java.lang.Object r2 = r2.get(r7)     // Catch:{ all -> 0x0027 }
            I2.M r2 = (I2.M) r2     // Catch:{ all -> 0x0027 }
            r3 = 0
            if (r10 != 0) goto L_0x0011
            r10 = r3
        L_0x0011:
            if (r2 != 0) goto L_0x0029
            I2.M r2 = new I2.M     // Catch:{ all -> 0x0027 }
            r2.<init>(r6, r7)     // Catch:{ all -> 0x0027 }
            java.util.HashMap r0 = r2.f2456a     // Catch:{ all -> 0x0027 }
            r0.put(r8, r8)     // Catch:{ all -> 0x0027 }
            F2.b r3 = I2.M.a(r2, r9, r10)     // Catch:{ all -> 0x0027 }
            java.util.HashMap r8 = r6.f2467a     // Catch:{ all -> 0x0027 }
            r8.put(r7, r2)     // Catch:{ all -> 0x0027 }
            goto L_0x0051
        L_0x0027:
            r7 = move-exception
            goto L_0x0071
        L_0x0029:
            S2.e r4 = r6.f2469c     // Catch:{ all -> 0x0027 }
            r5 = 0
            r4.removeMessages(r5, r7)     // Catch:{ all -> 0x0027 }
            java.util.HashMap r4 = r2.f2456a     // Catch:{ all -> 0x0027 }
            boolean r4 = r4.containsKey(r8)     // Catch:{ all -> 0x0027 }
            if (r4 != 0) goto L_0x0063
            java.util.HashMap r7 = r2.f2456a     // Catch:{ all -> 0x0027 }
            r7.put(r8, r8)     // Catch:{ all -> 0x0027 }
            int r7 = r2.f2457b     // Catch:{ all -> 0x0027 }
            r0 = 1
            if (r7 == r0) goto L_0x004a
            r8 = 2
            if (r7 == r8) goto L_0x0045
            goto L_0x0051
        L_0x0045:
            F2.b r3 = I2.M.a(r2, r9, r10)     // Catch:{ all -> 0x0027 }
            goto L_0x0051
        L_0x004a:
            android.content.ComponentName r7 = r2.f2461f     // Catch:{ all -> 0x0027 }
            android.os.IBinder r9 = r2.f2459d     // Catch:{ all -> 0x0027 }
            r8.onServiceConnected(r7, r9)     // Catch:{ all -> 0x0027 }
        L_0x0051:
            boolean r7 = r2.f2458c     // Catch:{ all -> 0x0027 }
            if (r7 == 0) goto L_0x0059
            F2.b r7 = F2.b.f1130e     // Catch:{ all -> 0x0027 }
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            return r7
        L_0x0059:
            if (r3 != 0) goto L_0x0061
            F2.b r3 = new F2.b     // Catch:{ all -> 0x0027 }
            r7 = -1
            r3.<init>(r7)     // Catch:{ all -> 0x0027 }
        L_0x0061:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            return r3
        L_0x0063:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0027 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0027 }
            java.lang.String r7 = r0.concat(r7)     // Catch:{ all -> 0x0027 }
            r8.<init>(r7)     // Catch:{ all -> 0x0027 }
            throw r8     // Catch:{ all -> 0x0027 }
        L_0x0071:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.O.c(I2.L, I2.H, java.lang.String, java.util.concurrent.Executor):F2.b");
    }

    public final void d(String str, ServiceConnection serviceConnection, boolean z9) {
        L l5 = new L(str, z9);
        D.h(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f2467a) {
            try {
                M m4 = (M) this.f2467a.get(l5);
                if (m4 == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(l5.toString()));
                } else if (m4.f2456a.containsKey(serviceConnection)) {
                    m4.f2456a.remove(serviceConnection);
                    if (m4.f2456a.isEmpty()) {
                        this.f2469c.sendMessageDelayed(this.f2469c.obtainMessage(0, l5), this.f2471e);
                    }
                } else {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(l5.toString()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
