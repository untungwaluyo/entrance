package I2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;

public final class M implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2456a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public int f2457b = 2;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2458c;

    /* renamed from: d  reason: collision with root package name */
    public IBinder f2459d;

    /* renamed from: e  reason: collision with root package name */
    public final L f2460e;

    /* renamed from: f  reason: collision with root package name */
    public ComponentName f2461f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ O f2462g;

    public M(O o5, L l5) {
        this.f2462g = o5;
        this.f2460e = l5;
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0064 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static F2.b a(I2.M r9, java.lang.String r10, java.util.concurrent.Executor r11) {
        /*
            I2.L r0 = r9.f2460e     // Catch:{ E -> 0x0070 }
            I2.O r1 = r9.f2462g     // Catch:{ E -> 0x0070 }
            android.content.Context r1 = r1.f2468b     // Catch:{ E -> 0x0070 }
            android.content.Intent r5 = r0.a(r1)     // Catch:{ E -> 0x0070 }
            r0 = 3
            r9.f2457b = r0
            android.os.StrictMode$VmPolicy r0 = android.os.StrictMode.getVmPolicy()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L_0x0027
            android.os.StrictMode$VmPolicy$Builder r1 = new android.os.StrictMode$VmPolicy$Builder
            r1.<init>(r0)
            android.os.StrictMode$VmPolicy$Builder r1 = M2.e.a(r1)
            android.os.StrictMode$VmPolicy r1 = r1.build()
            android.os.StrictMode.setVmPolicy(r1)
        L_0x0027:
            I2.O r1 = r9.f2462g     // Catch:{ all -> 0x0056 }
            L2.a r2 = r1.f2470d     // Catch:{ all -> 0x0056 }
            android.content.Context r3 = r1.f2468b     // Catch:{ all -> 0x0056 }
            r7 = 4225(0x1081, float:5.92E-42)
            r4 = r10
            r6 = r9
            r8 = r11
            boolean r10 = r2.d(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0056 }
            r9.f2458c = r10     // Catch:{ all -> 0x0056 }
            if (r10 == 0) goto L_0x0058
            I2.O r10 = r9.f2462g     // Catch:{ all -> 0x0056 }
            S2.e r10 = r10.f2469c     // Catch:{ all -> 0x0056 }
            I2.L r11 = r9.f2460e     // Catch:{ all -> 0x0056 }
            r1 = 1
            android.os.Message r10 = r10.obtainMessage(r1, r11)     // Catch:{ all -> 0x0056 }
            I2.O r11 = r9.f2462g     // Catch:{ all -> 0x0056 }
            S2.e r11 = r11.f2469c     // Catch:{ all -> 0x0056 }
            I2.O r9 = r9.f2462g     // Catch:{ all -> 0x0056 }
            long r1 = r9.f2472f     // Catch:{ all -> 0x0056 }
            r11.sendMessageDelayed(r10, r1)     // Catch:{ all -> 0x0056 }
            F2.b r9 = F2.b.f1130e     // Catch:{ all -> 0x0056 }
        L_0x0052:
            android.os.StrictMode.setVmPolicy(r0)
            goto L_0x0073
        L_0x0056:
            r9 = move-exception
            goto L_0x006c
        L_0x0058:
            r10 = 2
            r9.f2457b = r10     // Catch:{ all -> 0x0056 }
            I2.O r10 = r9.f2462g     // Catch:{ IllegalArgumentException -> 0x0064 }
            L2.a r11 = r10.f2470d     // Catch:{ IllegalArgumentException -> 0x0064 }
            android.content.Context r10 = r10.f2468b     // Catch:{ IllegalArgumentException -> 0x0064 }
            r11.c(r10, r9)     // Catch:{ IllegalArgumentException -> 0x0064 }
        L_0x0064:
            F2.b r9 = new F2.b     // Catch:{ all -> 0x0056 }
            r10 = 16
            r9.<init>(r10)     // Catch:{ all -> 0x0056 }
            goto L_0x0052
        L_0x006c:
            android.os.StrictMode.setVmPolicy(r0)
            throw r9
        L_0x0070:
            r9 = move-exception
            F2.b r9 = r9.f2439a
        L_0x0073:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.M.a(I2.M, java.lang.String, java.util.concurrent.Executor):F2.b");
    }

    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f2462g.f2467a) {
            try {
                this.f2462g.f2469c.removeMessages(1, this.f2460e);
                this.f2459d = iBinder;
                this.f2461f = componentName;
                for (ServiceConnection onServiceConnected : this.f2456a.values()) {
                    onServiceConnected.onServiceConnected(componentName, iBinder);
                }
                this.f2457b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f2462g.f2467a) {
            try {
                this.f2462g.f2469c.removeMessages(1, this.f2460e);
                this.f2459d = null;
                this.f2461f = componentName;
                for (ServiceConnection onServiceDisconnected : this.f2456a.values()) {
                    onServiceDisconnected.onServiceDisconnected(componentName);
                }
                this.f2457b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
