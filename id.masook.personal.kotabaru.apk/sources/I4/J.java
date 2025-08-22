package I4;

import A3.u;
import N2.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import f3.C0939p;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class J implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2611a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f2612b;

    /* renamed from: c  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f2613c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f2614d = new ArrayDeque();

    /* renamed from: e  reason: collision with root package name */
    public H f2615e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2616f = false;

    public J(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        Context applicationContext = context.getApplicationContext();
        this.f2611a = applicationContext;
        this.f2612b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f2613c = scheduledThreadPoolExecutor;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004e, code lost:
        if (L2.a.b().a(r4.f2611a, r4.f2612b, r4, 65) != false) goto L_0x0069;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a() {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x0031 }
        L_0x0007:
            java.util.ArrayDeque r0 = r4.f2614d     // Catch:{ all -> 0x0031 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0031 }
            if (r0 != 0) goto L_0x006b
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x0031 }
            I4.H r0 = r4.f2615e     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x0033
            boolean r0 = r0.isBinderAlive()     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x0033
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x0031 }
            java.util.ArrayDeque r0 = r4.f2614d     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0031 }
            I4.I r0 = (I4.I) r0     // Catch:{ all -> 0x0031 }
            I4.H r2 = r4.f2615e     // Catch:{ all -> 0x0031 }
            r2.a(r0)     // Catch:{ all -> 0x0031 }
            goto L_0x0007
        L_0x0031:
            r0 = move-exception
            goto L_0x006d
        L_0x0033:
            java.lang.String r0 = "FirebaseMessaging"
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x0031 }
            boolean r0 = r4.f2616f     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x003d
            goto L_0x0069
        L_0x003d:
            r0 = 1
            r4.f2616f = r0     // Catch:{ all -> 0x0031 }
            L2.a r0 = L2.a.b()     // Catch:{ SecurityException -> 0x0051 }
            android.content.Context r1 = r4.f2611a     // Catch:{ SecurityException -> 0x0051 }
            android.content.Intent r2 = r4.f2612b     // Catch:{ SecurityException -> 0x0051 }
            r3 = 65
            boolean r0 = r0.a(r1, r2, r4, r3)     // Catch:{ SecurityException -> 0x0051 }
            if (r0 == 0) goto L_0x0051
            goto L_0x0069
        L_0x0051:
            r0 = 0
            r4.f2616f = r0     // Catch:{ all -> 0x0031 }
        L_0x0054:
            java.util.ArrayDeque r0 = r4.f2614d     // Catch:{ all -> 0x0031 }
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x0031 }
            if (r1 != 0) goto L_0x0069
            java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0031 }
            I4.I r0 = (I4.I) r0     // Catch:{ all -> 0x0031 }
            f3.j r0 = r0.f2610b     // Catch:{ all -> 0x0031 }
            r1 = 0
            r0.c(r1)     // Catch:{ all -> 0x0031 }
            goto L_0x0054
        L_0x0069:
            monitor-exit(r4)
            return
        L_0x006b:
            monitor-exit(r4)
            return
        L_0x006d:
            monitor-exit(r4)     // Catch:{ all -> 0x0031 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.J.a():void");
    }

    public final synchronized C0939p b(Intent intent) {
        I i6;
        Log.isLoggable("FirebaseMessaging", 3);
        i6 = new I(intent);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f2613c;
        i6.f2610b.f16151a.b(scheduledThreadPoolExecutor, new C0.a(scheduledThreadPoolExecutor.schedule(new u((Object) i6, 5), 20, TimeUnit.SECONDS), 4));
        this.f2614d.add(i6);
        a();
        return i6.f2610b.f16151a;
    }

    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.f2616f = false;
            if (!(iBinder instanceof H)) {
                Objects.toString(iBinder);
                while (true) {
                    ArrayDeque arrayDeque = this.f2614d;
                    if (!arrayDeque.isEmpty()) {
                        ((I) arrayDeque.poll()).f2610b.c((Object) null);
                    } else {
                        return;
                    }
                }
            } else {
                this.f2615e = (H) iBinder;
                a();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        a();
    }
}
