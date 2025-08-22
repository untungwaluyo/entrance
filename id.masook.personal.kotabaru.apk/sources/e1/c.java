package E1;

import F2.h;
import I2.D;
import W1.n;
import W1.o;
import W1.q;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.util.Log;
import b3.C0357h0;
import b4.j;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.messaging.FirebaseMessaging;
import io.sentry.C1234o1;
import j4.C1294d;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;
import n4.C1444b;
import q8.C1627K;
import q8.C1628L;
import s8.g;
import u8.i;
import u8.p;
import v8.d;
import y4.C1884c;

public class c implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f905a;

    /* renamed from: b  reason: collision with root package name */
    public Object f906b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f907c;

    /* renamed from: d  reason: collision with root package name */
    public Object f908d;

    /* renamed from: e  reason: collision with root package name */
    public Object f909e;

    public c(C0357h0 h0Var, String str) {
        this.f905a = 4;
        Objects.requireNonNull(h0Var);
        this.f909e = h0Var;
        D.d(str);
        this.f908d = str;
    }

    public static IOException d(c cVar, IOException iOException, int i6) {
        boolean z9;
        boolean z10 = true;
        if ((i6 & 2) != 0) {
            z9 = false;
        } else {
            z9 = true;
        }
        if ((i6 & 4) != 0) {
            z10 = false;
        }
        if (iOException != null) {
            cVar.q(iOException);
        }
        cVar.getClass();
        u8.o oVar = (u8.o) cVar.f908d;
        if (z10) {
            if (iOException != null) {
                k.f(oVar, "call");
            } else {
                k.f(oVar, "call");
            }
        }
        if (z9) {
            if (iOException != null) {
                k.f(oVar, "call");
            } else {
                k.f(oVar, "call");
            }
        }
        return oVar.f(cVar, z10, z9, iOException);
    }

    public void a() {
        ((ConnectivityManager) ((h) this.f906b).get()).unregisterNetworkCallback((q) this.f909e);
    }

    public boolean b() {
        boolean z9;
        h hVar = (h) this.f906b;
        if (((ConnectivityManager) hVar.get()).getActiveNetwork() != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f907c = z9;
        try {
            ((ConnectivityManager) hVar.get()).registerDefaultNetworkCallback((q) this.f909e);
            return true;
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return false;
        }
    }

    public void c() {
        switch (this.f905a) {
            case 0:
                e.a((e) this.f909e, this, false);
                return;
            default:
                g gVar = (g) this.f909e;
                synchronized (gVar) {
                    try {
                        if (!this.f907c) {
                            if (k.a(((s8.c) this.f908d).f23288g, this)) {
                                gVar.c(this, false);
                            }
                            this.f907c = true;
                        } else {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public void e() {
        g gVar = (g) this.f909e;
        synchronized (gVar) {
            try {
                if (!this.f907c) {
                    if (k.a(((s8.c) this.f908d).f23288g, this)) {
                        gVar.c(this, true);
                    }
                    this.f907c = true;
                } else {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        s8.c cVar = (s8.c) this.f908d;
        if (k.a(cVar.f23288g, this)) {
            g gVar = (g) this.f909e;
            if (gVar.f23312l) {
                gVar.c(this, false);
            } else {
                cVar.f23287f = true;
            }
        }
    }

    public p g() {
        p pVar;
        v8.c e9 = ((d) this.f909e).e();
        if (e9 instanceof p) {
            pVar = (p) e9;
        } else {
            pVar = null;
        }
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("no connection for CONNECT tunnels");
    }

    public File h() {
        File file;
        synchronized (((e) this.f909e)) {
            try {
                d dVar = (d) this.f908d;
                if (dVar.f915f == this) {
                    if (!dVar.f914e) {
                        ((boolean[]) this.f906b)[0] = true;
                    }
                    file = dVar.f913d[0];
                    ((e) this.f909e).f917a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public synchronized void i() {
        try {
            if (!this.f907c) {
                Boolean o5 = o();
                this.f906b = o5;
                if (o5 == null) {
                    C4.g gVar = new C4.g(3);
                    j jVar = (j) ((C1884c) this.f908d);
                    jVar.a(jVar.f8874c, gVar);
                }
                this.f907c = true;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public synchronized boolean j() {
        boolean z9;
        try {
            i();
            Boolean bool = (Boolean) this.f906b;
            if (bool != null) {
                z9 = bool.booleanValue();
            } else {
                z9 = ((FirebaseMessaging) this.f909e).f14328a.h();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r5v5, types: [I8.F, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v7, types: [I8.F, java.lang.Object] */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:23|24|25|26) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r5 = new java.lang.Object();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005f, code lost:
        return r5;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0059 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public I8.F k(int r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.f909e
            s8.g r0 = (s8.g) r0
            monitor-enter(r0)
            boolean r1 = r4.f907c     // Catch:{ all -> 0x002f }
            if (r1 != 0) goto L_0x0060
            java.lang.Object r1 = r4.f908d     // Catch:{ all -> 0x002f }
            s8.c r1 = (s8.c) r1     // Catch:{ all -> 0x002f }
            E1.c r1 = r1.f23288g     // Catch:{ all -> 0x002f }
            boolean r1 = kotlin.jvm.internal.k.a(r1, r4)     // Catch:{ all -> 0x002f }
            if (r1 != 0) goto L_0x001c
            I8.f r5 = new I8.f     // Catch:{ all -> 0x002f }
            r5.<init>()     // Catch:{ all -> 0x002f }
            monitor-exit(r0)
            return r5
        L_0x001c:
            java.lang.Object r1 = r4.f908d     // Catch:{ all -> 0x002f }
            s8.c r1 = (s8.c) r1     // Catch:{ all -> 0x002f }
            boolean r1 = r1.f23286e     // Catch:{ all -> 0x002f }
            if (r1 != 0) goto L_0x0031
            java.lang.Object r1 = r4.f906b     // Catch:{ all -> 0x002f }
            boolean[] r1 = (boolean[]) r1     // Catch:{ all -> 0x002f }
            kotlin.jvm.internal.k.c(r1)     // Catch:{ all -> 0x002f }
            r2 = 1
            r1[r5] = r2     // Catch:{ all -> 0x002f }
            goto L_0x0031
        L_0x002f:
            r5 = move-exception
            goto L_0x0068
        L_0x0031:
            java.lang.Object r1 = r4.f908d     // Catch:{ all -> 0x002f }
            s8.c r1 = (s8.c) r1     // Catch:{ all -> 0x002f }
            java.util.ArrayList r1 = r1.f23285d     // Catch:{ all -> 0x002f }
            java.lang.Object r5 = r1.get(r5)     // Catch:{ all -> 0x002f }
            I8.y r5 = (I8.y) r5     // Catch:{ all -> 0x002f }
            s8.f r1 = r0.f23303b     // Catch:{ FileNotFoundException -> 0x0059 }
            r1.getClass()     // Catch:{ FileNotFoundException -> 0x0059 }
            java.lang.String r2 = "file"
            kotlin.jvm.internal.k.f(r5, r2)     // Catch:{ FileNotFoundException -> 0x0059 }
            I8.F r5 = r1.t(r5)     // Catch:{ FileNotFoundException -> 0x0059 }
            s8.h r1 = new s8.h     // Catch:{ all -> 0x002f }
            K5.d r2 = new K5.d     // Catch:{ all -> 0x002f }
            r3 = 13
            r2.<init>(r0, r4, r3)     // Catch:{ all -> 0x002f }
            r1.<init>(r5, r2)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)
            return r1
        L_0x0059:
            I8.f r5 = new I8.f     // Catch:{ all -> 0x002f }
            r5.<init>()     // Catch:{ all -> 0x002f }
            monitor-exit(r0)
            return r5
        L_0x0060:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch:{ all -> 0x002f }
            java.lang.String r1 = "Check failed."
            r5.<init>(r1)     // Catch:{ all -> 0x002f }
            throw r5     // Catch:{ all -> 0x002f }
        L_0x0068:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.c.k(int):I8.F");
    }

    public boolean l(int[] iArr) {
        k.f(iArr, "tableIds");
        ReentrantLock reentrantLock = (ReentrantLock) this.f908d;
        reentrantLock.lock();
        try {
            boolean z9 = false;
            for (int i6 : iArr) {
                long[] jArr = (long[]) this.f909e;
                long j = jArr[i6];
                jArr[i6] = 1 + j;
                if (j == 0) {
                    z9 = true;
                    this.f907c = true;
                }
            }
            return z9;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean m(int[] iArr) {
        k.f(iArr, "tableIds");
        ReentrantLock reentrantLock = (ReentrantLock) this.f908d;
        reentrantLock.lock();
        try {
            boolean z9 = false;
            for (int i6 : iArr) {
                long[] jArr = (long[]) this.f909e;
                long j = jArr[i6];
                jArr[i6] = j - 1;
                if (j == 1) {
                    z9 = true;
                    this.f907c = true;
                }
            }
            return z9;
        } finally {
            reentrantLock.unlock();
        }
    }

    public v8.g n(C1628L l5) {
        d dVar = (d) this.f909e;
        try {
            String c9 = C1628L.c(HttpHeaders.CONTENT_TYPE, l5);
            long f9 = dVar.f(l5);
            return new v8.g(c9, f9, com.bumptech.glide.d.b(new u8.h(this, dVar.d(l5), f9)));
        } catch (IOException e9) {
            k.f((u8.o) this.f908d, "call");
            q(e9);
            throw e9;
        }
    }

    public Boolean o() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        V3.g gVar = ((FirebaseMessaging) this.f909e).f14328a;
        gVar.a();
        Context context = gVar.f5977a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [q8.J, java.lang.Object] */
    public C1627K p(boolean z9) {
        try {
            C1627K g5 = ((d) this.f909e).g(z9);
            if (g5 != null) {
                g5.f22476m = this;
                g5.f22477n = new Object();
            }
            return g5;
        } catch (IOException e9) {
            k.f((u8.o) this.f908d, "call");
            q(e9);
            throw e9;
        }
    }

    public void q(IOException iOException) {
        this.f907c = true;
        ((d) this.f909e).e().a((u8.o) this.f908d, iOException);
    }

    public String r() {
        if (!this.f907c) {
            this.f907c = true;
            this.f906b = ((C0357h0) this.f909e).q().getString((String) this.f908d, (String) null);
        }
        return (String) this.f906b;
    }

    public void s(String str) {
        SharedPreferences.Editor edit = ((C0357h0) this.f909e).q().edit();
        edit.putString((String) this.f908d, str);
        edit.apply();
        this.f906b = str;
    }

    public c() {
        this.f905a = 5;
        this.f908d = null;
        this.f906b = C1234o1.AUTO;
        this.f907c = false;
        this.f909e = "manual";
    }

    public c(u8.o oVar, i iVar, d dVar) {
        this.f905a = 8;
        k.f(oVar, "call");
        k.f(iVar, "finder");
        this.f908d = oVar;
        this.f906b = iVar;
        this.f909e = dVar;
    }

    public c(h hVar, n nVar) {
        this.f905a = 3;
        this.f909e = new q(this, 0);
        this.f906b = hVar;
        this.f908d = nVar;
    }

    public c(C1444b bVar, boolean z9) {
        this.f905a = 6;
        this.f909e = bVar;
        this.f906b = new AtomicReference((Object) null);
        this.f907c = z9;
        this.f908d = new AtomicMarkableReference(new C1294d(z9 ? 8192 : 1024), false);
    }

    public c(int i6) {
        this.f905a = 1;
        this.f908d = new ReentrantLock();
        this.f909e = new long[i6];
        this.f906b = new boolean[i6];
    }

    public c(FirebaseMessaging firebaseMessaging, C1884c cVar) {
        this.f905a = 2;
        this.f909e = firebaseMessaging;
        this.f908d = cVar;
    }

    public c(e eVar, d dVar) {
        boolean[] zArr;
        this.f905a = 0;
        this.f909e = eVar;
        this.f908d = dVar;
        if (dVar.f914e) {
            zArr = null;
        } else {
            zArr = new boolean[eVar.f923g];
        }
        this.f906b = zArr;
    }

    public c(g gVar, s8.c cVar) {
        boolean[] zArr;
        this.f905a = 7;
        this.f909e = gVar;
        this.f908d = cVar;
        if (cVar.f23286e) {
            zArr = null;
        } else {
            gVar.getClass();
            zArr = new boolean[2];
        }
        this.f906b = zArr;
    }
}
