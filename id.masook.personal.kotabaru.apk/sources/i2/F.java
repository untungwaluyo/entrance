package I2;

import S2.e;
import android.os.Looper;

public final class F extends e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0073e f2440a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public F(C0073e eVar, Looper looper) {
        super(looper, 2);
        this.f2440a = eVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: android.app.PendingIntent} */
    /* JADX WARNING: type inference failed for: r10v8, types: [android.os.Parcelable] */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0034, code lost:
        if (r0 == 5) goto L_0x0036;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r10) {
        /*
            r9 = this;
            I2.e r0 = r9.f2440a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f2496w
            int r0 = r0.get()
            int r1 = r10.arg1
            r2 = 7
            r3 = 2
            r4 = 1
            if (r0 == r1) goto L_0x0024
            int r0 = r10.what
            if (r0 == r3) goto L_0x0019
            if (r0 == r4) goto L_0x0019
            if (r0 != r2) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            return
        L_0x0019:
            java.lang.Object r10 = r10.obj
            I2.x r10 = (I2.x) r10
            r10.getClass()
            r10.d()
            return
        L_0x0024:
            int r0 = r10.what
            r1 = 4
            r5 = 5
            if (r0 == r4) goto L_0x0036
            if (r0 == r2) goto L_0x0036
            if (r0 != r1) goto L_0x0034
            I2.e r0 = r9.f2440a
            r0.getClass()
            goto L_0x0036
        L_0x0034:
            if (r0 != r5) goto L_0x003e
        L_0x0036:
            I2.e r0 = r9.f2440a
            boolean r0 = r0.g()
            if (r0 == 0) goto L_0x0172
        L_0x003e:
            int r0 = r10.what
            r6 = 8
            r7 = 0
            r8 = 3
            if (r0 != r1) goto L_0x0094
            I2.e r0 = r9.f2440a
            F2.b r1 = new F2.b
            int r10 = r10.arg2
            r1.<init>(r10)
            r0.f2493t = r1
            boolean r10 = r0.f2494u
            if (r10 == 0) goto L_0x0056
            goto L_0x007a
        L_0x0056:
            java.lang.String r10 = r0.u()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 == 0) goto L_0x0061
            goto L_0x007a
        L_0x0061:
            boolean r10 = android.text.TextUtils.isEmpty(r7)
            if (r10 == 0) goto L_0x0068
            goto L_0x007a
        L_0x0068:
            java.lang.String r10 = r0.u()     // Catch:{ ClassNotFoundException -> 0x007a }
            java.lang.Class.forName(r10)     // Catch:{ ClassNotFoundException -> 0x007a }
            I2.e r10 = r9.f2440a
            boolean r0 = r10.f2494u
            if (r0 == 0) goto L_0x0076
            goto L_0x007a
        L_0x0076:
            r10.A(r8, r7)
            return
        L_0x007a:
            I2.e r10 = r9.f2440a
            F2.b r0 = r10.f2493t
            if (r0 == 0) goto L_0x0081
            goto L_0x0086
        L_0x0081:
            F2.b r0 = new F2.b
            r0.<init>(r6)
        L_0x0086:
            I2.d r10 = r10.j
            r10.a(r0)
            I2.e r10 = r9.f2440a
            r10.getClass()
            java.lang.System.currentTimeMillis()
            return
        L_0x0094:
            if (r0 != r5) goto L_0x00b0
            I2.e r10 = r9.f2440a
            F2.b r0 = r10.f2493t
            if (r0 == 0) goto L_0x009d
            goto L_0x00a2
        L_0x009d:
            F2.b r0 = new F2.b
            r0.<init>(r6)
        L_0x00a2:
            I2.d r10 = r10.j
            r10.a(r0)
            I2.e r10 = r9.f2440a
            r10.getClass()
            java.lang.System.currentTimeMillis()
            return
        L_0x00b0:
            if (r0 != r8) goto L_0x00d2
            java.lang.Object r0 = r10.obj
            boolean r1 = r0 instanceof android.app.PendingIntent
            if (r1 == 0) goto L_0x00bb
            r7 = r0
            android.app.PendingIntent r7 = (android.app.PendingIntent) r7
        L_0x00bb:
            F2.b r0 = new F2.b
            int r10 = r10.arg2
            r0.<init>(r10, r7)
            I2.e r10 = r9.f2440a
            I2.d r10 = r10.j
            r10.a(r0)
            I2.e r10 = r9.f2440a
            r10.getClass()
            java.lang.System.currentTimeMillis()
            return
        L_0x00d2:
            r1 = 6
            if (r0 != r1) goto L_0x00f0
            I2.e r0 = r9.f2440a
            r0.A(r5, r7)
            I2.e r0 = r9.f2440a
            I2.b r0 = r0.f2488o
            if (r0 == 0) goto L_0x00e5
            int r10 = r10.arg2
            r0.d(r10)
        L_0x00e5:
            I2.e r10 = r9.f2440a
            r10.x()
            I2.e r10 = r9.f2440a
            I2.C0073e.z(r10, r5, r4, r7)
            return
        L_0x00f0:
            if (r0 != r3) goto L_0x0106
            I2.e r0 = r9.f2440a
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x00fb
            goto L_0x0106
        L_0x00fb:
            java.lang.Object r10 = r10.obj
            I2.x r10 = (I2.x) r10
            r10.getClass()
            r10.d()
            return
        L_0x0106:
            int r0 = r10.what
            if (r0 == r3) goto L_0x0120
            if (r0 == r4) goto L_0x0120
            if (r0 != r2) goto L_0x010f
            goto L_0x0120
        L_0x010f:
            java.lang.String r10 = "Don't know how to handle message: "
            java.lang.String r10 = kotlin.jvm.internal.j.e(r0, r10)
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            java.lang.String r1 = "GmsClient"
            android.util.Log.wtf(r1, r10, r0)
            return
        L_0x0120:
            java.lang.Object r10 = r10.obj
            r0 = r10
            I2.x r0 = (I2.x) r0
            monitor-enter(r0)
            java.lang.Boolean r10 = r0.f2566a     // Catch:{ all -> 0x0130 }
            boolean r1 = r0.f2567b     // Catch:{ all -> 0x0130 }
            if (r1 == 0) goto L_0x0132
            r0.toString()     // Catch:{ all -> 0x0130 }
            goto L_0x0132
        L_0x0130:
            r10 = move-exception
            goto L_0x0170
        L_0x0132:
            monitor-exit(r0)     // Catch:{ all -> 0x0130 }
            if (r10 == 0) goto L_0x0165
            I2.e r10 = r0.f2571f
            int r1 = r0.f2569d
            if (r1 != 0) goto L_0x014d
            boolean r1 = r0.b()
            if (r1 != 0) goto L_0x0165
            r10.A(r4, r7)
            F2.b r10 = new F2.b
            r10.<init>(r6, r7)
            r0.a(r10)
            goto L_0x0165
        L_0x014d:
            r10.A(r4, r7)
            android.os.Bundle r10 = r0.f2570e
            if (r10 == 0) goto L_0x015d
            java.lang.String r2 = "pendingIntent"
            android.os.Parcelable r10 = r10.getParcelable(r2)
            r7 = r10
            android.app.PendingIntent r7 = (android.app.PendingIntent) r7
        L_0x015d:
            F2.b r10 = new F2.b
            r10.<init>(r1, r7)
            r0.a(r10)
        L_0x0165:
            monitor-enter(r0)
            r0.f2567b = r4     // Catch:{ all -> 0x016d }
            monitor-exit(r0)     // Catch:{ all -> 0x016d }
            r0.d()
            return
        L_0x016d:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x016d }
            throw r10
        L_0x0170:
            monitor-exit(r0)     // Catch:{ all -> 0x0130 }
            throw r10
        L_0x0172:
            java.lang.Object r10 = r10.obj
            I2.x r10 = (I2.x) r10
            r10.getClass()
            r10.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.F.handleMessage(android.os.Message):void");
    }
}
