package B2;

import F2.a;
import F2.f;
import I2.D;
import R2.c;
import R2.d;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public a f397a;

    /* renamed from: b  reason: collision with root package name */
    public d f398b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f399c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f400d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public d f401e;

    /* renamed from: f  reason: collision with root package name */
    public final Context f402f;

    /* renamed from: g  reason: collision with root package name */
    public final long f403g;

    public b(Context context) {
        D.g(context);
        Context applicationContext = context.getApplicationContext();
        this.f402f = applicationContext != null ? applicationContext : context;
        this.f399c = false;
        this.f403g = -1;
    }

    public static a a(Context context) {
        b bVar = new b(context);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            bVar.c();
            a e9 = bVar.e();
            d(e9, SystemClock.elapsedRealtime() - elapsedRealtime, (Throwable) null);
            bVar.b();
            return e9;
        } catch (Throwable th) {
            bVar.b();
            throw th;
        }
    }

    public static void d(a aVar, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            String str = "1";
            hashMap.put("app_context", str);
            if (aVar != null) {
                if (true != aVar.f395b) {
                    str = "0";
                }
                hashMap.put("limit_ad_tracking", str);
                String str2 = aVar.f396c;
                if (str2 != null) {
                    hashMap.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th != null) {
                hashMap.put("error", th.getClass().getName());
            }
            hashMap.put("tag", "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j));
            new c(hashMap).start();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x002b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r3 = this;
            java.lang.String r0 = "Calling this from your main thread can lead to deadlock"
            I2.D.f(r0)
            monitor-enter(r3)
            android.content.Context r0 = r3.f402f     // Catch:{ all -> 0x0028 }
            if (r0 == 0) goto L_0x002a
            F2.a r0 = r3.f397a     // Catch:{ all -> 0x0028 }
            if (r0 != 0) goto L_0x000f
            goto L_0x002a
        L_0x000f:
            boolean r0 = r3.f399c     // Catch:{ all -> 0x001e }
            if (r0 == 0) goto L_0x001e
            L2.a r0 = L2.a.b()     // Catch:{ all -> 0x001e }
            android.content.Context r1 = r3.f402f     // Catch:{ all -> 0x001e }
            F2.a r2 = r3.f397a     // Catch:{ all -> 0x001e }
            r0.c(r1, r2)     // Catch:{ all -> 0x001e }
        L_0x001e:
            r0 = 0
            r3.f399c = r0     // Catch:{ all -> 0x0028 }
            r0 = 0
            r3.f398b = r0     // Catch:{ all -> 0x0028 }
            r3.f397a = r0     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            return
        L_0x0028:
            r0 = move-exception
            goto L_0x002c
        L_0x002a:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            return
        L_0x002c:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.b.b():void");
    }

    public final void c() {
        d dVar;
        D.f("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f399c) {
                    b();
                }
                Context context = this.f402f;
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                int b9 = f.f1144b.b(context, 12451000);
                if (b9 != 0) {
                    if (b9 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                }
                a aVar = new a();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                if (L2.a.b().a(context, intent, aVar, 1)) {
                    this.f397a = aVar;
                    IBinder a3 = aVar.a(TimeUnit.MILLISECONDS);
                    int i6 = c.f5021g;
                    IInterface queryLocalInterface = a3.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    if (queryLocalInterface instanceof d) {
                        dVar = (d) queryLocalInterface;
                    } else {
                        dVar = new R2.b(a3);
                    }
                    this.f398b = dVar;
                    this.f399c = true;
                } else {
                    throw new IOException("Connection failure");
                }
            } catch (PackageManager.NameNotFoundException unused) {
                throw new Exception();
            } catch (InterruptedException unused2) {
                throw new IOException("Interrupted exception");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:44|45|46) */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009a, code lost:
        throw new java.io.IOException("Remote exception");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:44:0x0093 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final B2.a e() {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = "Calling this from your main thread can lead to deadlock"
            I2.D.f(r1)
            monitor-enter(r7)
            boolean r1 = r7.f399c     // Catch:{ all -> 0x0027 }
            if (r1 != 0) goto L_0x003e
            java.lang.Object r1 = r7.f400d     // Catch:{ all -> 0x0027 }
            monitor-enter(r1)     // Catch:{ all -> 0x0027 }
            B2.d r2 = r7.f401e     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0034
            boolean r2 = r2.f408d     // Catch:{ all -> 0x0032 }
            if (r2 == 0) goto L_0x0034
            monitor-exit(r1)     // Catch:{ all -> 0x0032 }
            r7.c()     // Catch:{ Exception -> 0x0029 }
            boolean r1 = r7.f399c     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x001f
            goto L_0x003e
        L_0x001f:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0027 }
            java.lang.String r1 = "AdvertisingIdClient cannot reconnect."
            r0.<init>(r1)     // Catch:{ all -> 0x0027 }
            throw r0     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r0 = move-exception
            goto L_0x009b
        L_0x0029:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x0027 }
            java.lang.String r2 = "AdvertisingIdClient cannot reconnect."
            r1.<init>(r2, r0)     // Catch:{ all -> 0x0027 }
            throw r1     // Catch:{ all -> 0x0027 }
        L_0x0032:
            r0 = move-exception
            goto L_0x003c
        L_0x0034:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0032 }
            java.lang.String r2 = "AdvertisingIdClient is not connected."
            r0.<init>(r2)     // Catch:{ all -> 0x0032 }
            throw r0     // Catch:{ all -> 0x0032 }
        L_0x003c:
            monitor-exit(r1)     // Catch:{ all -> 0x0032 }
            throw r0     // Catch:{ all -> 0x0027 }
        L_0x003e:
            F2.a r1 = r7.f397a     // Catch:{ all -> 0x0027 }
            I2.D.g(r1)     // Catch:{ all -> 0x0027 }
            R2.d r1 = r7.f398b     // Catch:{ all -> 0x0027 }
            I2.D.g(r1)     // Catch:{ all -> 0x0027 }
            B2.a r1 = new B2.a     // Catch:{ RemoteException -> 0x0093 }
            R2.d r2 = r7.f398b     // Catch:{ RemoteException -> 0x0093 }
            R2.b r2 = (R2.b) r2     // Catch:{ RemoteException -> 0x0093 }
            r2.getClass()     // Catch:{ RemoteException -> 0x0093 }
            android.os.Parcel r3 = android.os.Parcel.obtain()     // Catch:{ RemoteException -> 0x0093 }
            java.lang.String r4 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"
            r3.writeInterfaceToken(r4)     // Catch:{ RemoteException -> 0x0093 }
            r4 = 1
            android.os.Parcel r2 = r2.d(r3, r4)     // Catch:{ RemoteException -> 0x0093 }
            java.lang.String r3 = r2.readString()     // Catch:{ RemoteException -> 0x0093 }
            r2.recycle()     // Catch:{ RemoteException -> 0x0093 }
            R2.d r2 = r7.f398b     // Catch:{ RemoteException -> 0x0093 }
            R2.b r2 = (R2.b) r2     // Catch:{ RemoteException -> 0x0093 }
            r2.getClass()     // Catch:{ RemoteException -> 0x0093 }
            android.os.Parcel r5 = android.os.Parcel.obtain()     // Catch:{ RemoteException -> 0x0093 }
            java.lang.String r6 = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService"
            r5.writeInterfaceToken(r6)     // Catch:{ RemoteException -> 0x0093 }
            int r6 = R2.a.f5019a     // Catch:{ RemoteException -> 0x0093 }
            r5.writeInt(r4)     // Catch:{ RemoteException -> 0x0093 }
            r6 = 2
            android.os.Parcel r2 = r2.d(r5, r6)     // Catch:{ RemoteException -> 0x0093 }
            int r5 = r2.readInt()     // Catch:{ RemoteException -> 0x0093 }
            if (r5 == 0) goto L_0x0087
            goto L_0x0088
        L_0x0087:
            r4 = 0
        L_0x0088:
            r2.recycle()     // Catch:{ RemoteException -> 0x0093 }
            r1.<init>((java.lang.String) r3, (boolean) r4, (int) r0)     // Catch:{ RemoteException -> 0x0093 }
            monitor-exit(r7)     // Catch:{ all -> 0x0027 }
            r7.f()
            return r1
        L_0x0093:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0027 }
            java.lang.String r1 = "Remote exception"
            r0.<init>(r1)     // Catch:{ all -> 0x0027 }
            throw r0     // Catch:{ all -> 0x0027 }
        L_0x009b:
            monitor-exit(r7)     // Catch:{ all -> 0x0027 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.b.e():B2.a");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:2|3|(3:5|6|7)|9|10|(1:12)|13) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0014 */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f400d
            monitor-enter(r0)
            B2.d r1 = r6.f401e     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0014
            java.util.concurrent.CountDownLatch r1 = r1.f407c     // Catch:{ all -> 0x0012 }
            r1.countDown()     // Catch:{ all -> 0x0012 }
            B2.d r1 = r6.f401e     // Catch:{ InterruptedException -> 0x0014 }
            r1.join()     // Catch:{ InterruptedException -> 0x0014 }
            goto L_0x0014
        L_0x0012:
            r1 = move-exception
            goto L_0x0025
        L_0x0014:
            long r1 = r6.f403g     // Catch:{ all -> 0x0012 }
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L_0x0023
            B2.d r3 = new B2.d     // Catch:{ all -> 0x0012 }
            r3.<init>(r6, r1)     // Catch:{ all -> 0x0012 }
            r6.f401e = r3     // Catch:{ all -> 0x0012 }
        L_0x0023:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            return
        L_0x0025:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.b.f():void");
    }

    public final void finalize() {
        b();
        super.finalize();
    }
}
