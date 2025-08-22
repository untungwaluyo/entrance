package E2;

import L2.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class n implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public int f973a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Messenger f974b;

    /* renamed from: c  reason: collision with root package name */
    public c f975c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f976d;

    /* renamed from: e  reason: collision with root package name */
    public final SparseArray f977e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ q f978f;

    public n(q qVar) {
        this.f978f = qVar;
        Handler handler = new Handler(Looper.getMainLooper(), new m(this, 0));
        Looper.getMainLooper();
        this.f974b = new Messenger(handler);
        this.f976d = new ArrayDeque();
        this.f977e = new SparseArray();
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 112 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void a(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            r0 = 0
            r1.b(r2, r0)     // Catch:{ all -> 0x0009 }
            monitor-exit(r1)
            return
        L_0x0007:
            monitor-exit(r1)     // Catch:{ all -> 0x0009 }
            throw r2
        L_0x0009:
            r2 = move-exception
            goto L_0x0007
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.n.a(java.lang.String):void");
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Exception, E2.p] */
    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i6 = this.f973a;
            if (i6 == 0) {
                throw new IllegalStateException();
            } else if (i6 == 1 || i6 == 2) {
                Log.isLoggable("MessengerIpcClient", 2);
                this.f973a = 4;
                a.b().c((Context) this.f978f.f986b, this);
                ? exc = new Exception(str, securityException);
                Iterator it = this.f976d.iterator();
                while (it.hasNext()) {
                    ((o) it.next()).b(exc);
                }
                this.f976d.clear();
                for (int i9 = 0; i9 < this.f977e.size(); i9++) {
                    ((o) this.f977e.valueAt(i9)).b(exc);
                }
                this.f977e.clear();
            } else if (i6 == 3) {
                this.f973a = 4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c() {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.f973a     // Catch:{ all -> 0x002d }
            r1 = 2
            if (r0 != r1) goto L_0x002f
            java.util.ArrayDeque r0 = r2.f976d     // Catch:{ all -> 0x002d }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x002f
            android.util.SparseArray r0 = r2.f977e     // Catch:{ all -> 0x002d }
            int r0 = r0.size()     // Catch:{ all -> 0x002d }
            if (r0 != 0) goto L_0x002f
            java.lang.String r0 = "MessengerIpcClient"
            android.util.Log.isLoggable(r0, r1)     // Catch:{ all -> 0x002d }
            r0 = 3
            r2.f973a = r0     // Catch:{ all -> 0x002d }
            E2.q r0 = r2.f978f     // Catch:{ all -> 0x002d }
            L2.a r1 = L2.a.b()     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r0.f986b     // Catch:{ all -> 0x002d }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x002d }
            r1.c(r0, r2)     // Catch:{ all -> 0x002d }
            monitor-exit(r2)
            return
        L_0x002d:
            r0 = move-exception
            goto L_0x0031
        L_0x002f:
            monitor-exit(r2)
            return
        L_0x0031:
            monitor-exit(r2)     // Catch:{ all -> 0x002d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.n.c():void");
    }

    public final synchronized boolean d(o oVar) {
        int i6 = this.f973a;
        if (i6 == 0) {
            this.f976d.add(oVar);
            if (this.f973a == 0) {
                Log.isLoggable("MessengerIpcClient", 2);
                this.f973a = 1;
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                try {
                    if (!a.b().a((Context) this.f978f.f986b, intent, this, 1)) {
                        a("Unable to bind to service");
                    } else {
                        ((ScheduledExecutorService) this.f978f.f987c).schedule(new l(this, 1), 30, TimeUnit.SECONDS);
                    }
                } catch (SecurityException e9) {
                    b("Unable to bind to service", e9);
                }
            } else {
                throw new IllegalStateException();
            }
        } else if (i6 == 1) {
            this.f976d.add(oVar);
            return true;
        } else if (i6 != 2) {
            return false;
        } else {
            this.f976d.add(oVar);
            ((ScheduledExecutorService) this.f978f.f987c).execute(new l(this, 0));
            return true;
        }
        return true;
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        ((ScheduledExecutorService) this.f978f.f987c).execute(new U3.a((Object) this, (Object) iBinder, 1));
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        ((ScheduledExecutorService) this.f978f.f987c).execute(new l(this, 2));
    }
}
