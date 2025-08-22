package e3;

import I2.D;
import M2.c;
import M2.d;
import O2.b;
import W2.a;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: e3.a  reason: case insensitive filesystem */
public final class C0868a {

    /* renamed from: n  reason: collision with root package name */
    public static final long f15850n = TimeUnit.DAYS.toMillis(366);

    /* renamed from: o  reason: collision with root package name */
    public static volatile ScheduledExecutorService f15851o = null;

    /* renamed from: p  reason: collision with root package name */
    public static final Object f15852p = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f15853a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final PowerManager.WakeLock f15854b;

    /* renamed from: c  reason: collision with root package name */
    public int f15855c = 0;

    /* renamed from: d  reason: collision with root package name */
    public ScheduledFuture f15856d;

    /* renamed from: e  reason: collision with root package name */
    public long f15857e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f15858f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public boolean f15859g = true;

    /* renamed from: h  reason: collision with root package name */
    public a f15860h;

    /* renamed from: i  reason: collision with root package name */
    public final M2.a f15861i = M2.a.f3912a;
    public final String j;

    /* renamed from: k  reason: collision with root package name */
    public final HashMap f15862k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public final AtomicInteger f15863l = new AtomicInteger(0);

    /* renamed from: m  reason: collision with root package name */
    public final ScheduledExecutorService f15864m;

    public C0868a(Context context) {
        String str;
        String packageName = context.getPackageName();
        D.e("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f15860h = null;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            if ("wake:com.google.firebase.iid.WakeLockHolder".length() != 0) {
                str = "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder");
            } else {
                str = new String("*gcore*:");
            }
            this.j = str;
        } else {
            this.j = "wake:com.google.firebase.iid.WakeLockHolder";
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            this.f15854b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
            if (d.b(context)) {
                int i6 = c.f3922a;
                packageName = (packageName == null || packageName.trim().isEmpty()) ? context.getPackageName() : packageName;
                if (!(context.getPackageManager() == null || packageName == null)) {
                    try {
                        ApplicationInfo a3 = b.a(context).a(0, packageName);
                        if (a3 == null) {
                            "Could not get applicationInfo from package: ".concat(packageName);
                        } else {
                            int i9 = a3.uid;
                            workSource = new WorkSource();
                            d.a(workSource, i9, packageName);
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        "Could not find package: ".concat(packageName);
                    }
                }
                if (workSource != null) {
                    try {
                        this.f15854b.setWorkSource(workSource);
                    } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e9) {
                        Log.wtf("WakeLock", e9.toString());
                    }
                }
            }
            ScheduledExecutorService scheduledExecutorService = f15851o;
            if (scheduledExecutorService == null) {
                synchronized (f15852p) {
                    try {
                        scheduledExecutorService = f15851o;
                        if (scheduledExecutorService == null) {
                            scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                            f15851o = scheduledExecutorService;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f15864m = scheduledExecutorService;
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("expected a non-null reference", 0, 29);
        throw new RuntimeException(sb.toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: e3.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v19, resolved type: e3.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v20, resolved type: e3.b} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(long r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r8.f15863l
            r0.incrementAndGet()
            long r0 = f15850n
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r0 = java.lang.Math.min(r2, r0)
            r4 = 1
            long r0 = java.lang.Math.max(r0, r4)
            r4 = 0
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0020
            long r0 = java.lang.Math.min(r9, r0)
        L_0x0020:
            java.lang.Object r9 = r8.f15853a
            monitor-enter(r9)
            boolean r10 = r8.b()     // Catch:{ all -> 0x003b }
            if (r10 != 0) goto L_0x003d
            W2.a r10 = W2.a.f6195a     // Catch:{ all -> 0x003b }
            r8.f15860h = r10     // Catch:{ all -> 0x003b }
            android.os.PowerManager$WakeLock r10 = r8.f15854b     // Catch:{ all -> 0x003b }
            r10.acquire()     // Catch:{ all -> 0x003b }
            M2.a r10 = r8.f15861i     // Catch:{ all -> 0x003b }
            r10.getClass()     // Catch:{ all -> 0x003b }
            android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x003b }
            goto L_0x003d
        L_0x003b:
            r10 = move-exception
            goto L_0x0099
        L_0x003d:
            int r10 = r8.f15855c     // Catch:{ all -> 0x003b }
            int r10 = r10 + 1
            r8.f15855c = r10     // Catch:{ all -> 0x003b }
            boolean r10 = r8.f15859g     // Catch:{ all -> 0x003b }
            r4 = 0
            if (r10 == 0) goto L_0x004b
            android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x003b }
        L_0x004b:
            java.util.HashMap r10 = r8.f15862k     // Catch:{ all -> 0x003b }
            java.lang.Object r10 = r10.get(r4)     // Catch:{ all -> 0x003b }
            e3.b r10 = (e3.b) r10     // Catch:{ all -> 0x003b }
            if (r10 != 0) goto L_0x005f
            e3.b r10 = new e3.b     // Catch:{ all -> 0x003b }
            r10.<init>()     // Catch:{ all -> 0x003b }
            java.util.HashMap r5 = r8.f15862k     // Catch:{ all -> 0x003b }
            r5.put(r4, r10)     // Catch:{ all -> 0x003b }
        L_0x005f:
            int r4 = r10.f15865a     // Catch:{ all -> 0x003b }
            int r4 = r4 + 1
            r10.f15865a = r4     // Catch:{ all -> 0x003b }
            M2.a r10 = r8.f15861i     // Catch:{ all -> 0x003b }
            r10.getClass()     // Catch:{ all -> 0x003b }
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x003b }
            long r6 = r2 - r4
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 <= 0) goto L_0x0076
            long r2 = r4 + r0
        L_0x0076:
            long r4 = r8.f15857e     // Catch:{ all -> 0x003b }
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 <= 0) goto L_0x0097
            r8.f15857e = r2     // Catch:{ all -> 0x003b }
            java.util.concurrent.ScheduledFuture r10 = r8.f15856d     // Catch:{ all -> 0x003b }
            if (r10 == 0) goto L_0x0086
            r2 = 0
            r10.cancel(r2)     // Catch:{ all -> 0x003b }
        L_0x0086:
            java.util.concurrent.ScheduledExecutorService r10 = r8.f15864m     // Catch:{ all -> 0x003b }
            E2.e r2 = new E2.e     // Catch:{ all -> 0x003b }
            r3 = 23
            r2.<init>((java.lang.Object) r8, (int) r3)     // Catch:{ all -> 0x003b }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x003b }
            java.util.concurrent.ScheduledFuture r10 = r10.schedule(r2, r0, r3)     // Catch:{ all -> 0x003b }
            r8.f15856d = r10     // Catch:{ all -> 0x003b }
        L_0x0097:
            monitor-exit(r9)     // Catch:{ all -> 0x003b }
            return
        L_0x0099:
            monitor-exit(r9)     // Catch:{ all -> 0x003b }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.C0868a.a(long):void");
    }

    public final boolean b() {
        boolean z9;
        synchronized (this.f15853a) {
            if (this.f15855c > 0) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    public final void c() {
        if (this.f15863l.decrementAndGet() < 0) {
            String.valueOf(this.j).concat(" release without a matched acquire!");
        }
        synchronized (this.f15853a) {
            try {
                if (this.f15859g) {
                    TextUtils.isEmpty((CharSequence) null);
                }
                if (this.f15862k.containsKey((Object) null)) {
                    b bVar = (b) this.f15862k.get((Object) null);
                    if (bVar != null) {
                        int i6 = bVar.f15865a - 1;
                        bVar.f15865a = i6;
                        if (i6 == 0) {
                            this.f15862k.remove((Object) null);
                        }
                    }
                } else {
                    String.valueOf(this.j).concat(" counter does not exist");
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f15858f;
        if (!hashSet.isEmpty()) {
            ArrayList arrayList = new ArrayList(hashSet);
            hashSet.clear();
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0098, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f15853a
            monitor-enter(r0)
            boolean r1 = r5.b()     // Catch:{ all -> 0x000b }
            if (r1 != 0) goto L_0x000e
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r1 = move-exception
            goto L_0x0099
        L_0x000e:
            boolean r1 = r5.f15859g     // Catch:{ all -> 0x000b }
            r2 = 0
            if (r1 == 0) goto L_0x001e
            int r1 = r5.f15855c     // Catch:{ all -> 0x000b }
            int r1 = r1 + -1
            r5.f15855c = r1     // Catch:{ all -> 0x000b }
            if (r1 > 0) goto L_0x001c
            goto L_0x0020
        L_0x001c:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x001e:
            r5.f15855c = r2     // Catch:{ all -> 0x000b }
        L_0x0020:
            r5.d()     // Catch:{ all -> 0x000b }
            java.util.HashMap r1 = r5.f15862k     // Catch:{ all -> 0x000b }
            java.util.Collection r1 = r1.values()     // Catch:{ all -> 0x000b }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x000b }
        L_0x002d:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x000b }
            if (r3 == 0) goto L_0x003c
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x000b }
            e3.b r3 = (e3.b) r3     // Catch:{ all -> 0x000b }
            r3.f15865a = r2     // Catch:{ all -> 0x000b }
            goto L_0x002d
        L_0x003c:
            java.util.HashMap r1 = r5.f15862k     // Catch:{ all -> 0x000b }
            r1.clear()     // Catch:{ all -> 0x000b }
            java.util.concurrent.ScheduledFuture r1 = r5.f15856d     // Catch:{ all -> 0x000b }
            r3 = 0
            if (r1 == 0) goto L_0x004f
            r1.cancel(r2)     // Catch:{ all -> 0x000b }
            r5.f15856d = r3     // Catch:{ all -> 0x000b }
            r1 = 0
            r5.f15857e = r1     // Catch:{ all -> 0x000b }
        L_0x004f:
            android.os.PowerManager$WakeLock r1 = r5.f15854b     // Catch:{ all -> 0x000b }
            boolean r1 = r1.isHeld()     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x008c
            android.os.PowerManager$WakeLock r1 = r5.f15854b     // Catch:{ RuntimeException -> 0x0065 }
            r1.release()     // Catch:{ RuntimeException -> 0x0065 }
            W2.a r1 = r5.f15860h     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x0097
            r5.f15860h = r3     // Catch:{ all -> 0x000b }
            goto L_0x0097
        L_0x0063:
            r1 = move-exception
            goto L_0x0085
        L_0x0065:
            r1 = move-exception
            java.lang.Class r2 = r1.getClass()     // Catch:{ all -> 0x0063 }
            java.lang.Class<java.lang.RuntimeException> r4 = java.lang.RuntimeException.class
            boolean r2 = r2.equals(r4)     // Catch:{ all -> 0x0063 }
            if (r2 == 0) goto L_0x0084
            java.lang.String r1 = r5.j     // Catch:{ all -> 0x0063 }
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ all -> 0x0063 }
            java.lang.String r2 = " failed to release!"
            r1.concat(r2)     // Catch:{ all -> 0x0063 }
            W2.a r1 = r5.f15860h     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x0097
            r5.f15860h = r3     // Catch:{ all -> 0x000b }
            goto L_0x0097
        L_0x0084:
            throw r1     // Catch:{ all -> 0x0063 }
        L_0x0085:
            W2.a r2 = r5.f15860h     // Catch:{ all -> 0x000b }
            if (r2 == 0) goto L_0x008b
            r5.f15860h = r3     // Catch:{ all -> 0x000b }
        L_0x008b:
            throw r1     // Catch:{ all -> 0x000b }
        L_0x008c:
            java.lang.String r1 = r5.j     // Catch:{ all -> 0x000b }
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch:{ all -> 0x000b }
            java.lang.String r2 = " should be held!"
            r1.concat(r2)     // Catch:{ all -> 0x000b }
        L_0x0097:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x0099:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e3.C0868a.e():void");
    }
}
