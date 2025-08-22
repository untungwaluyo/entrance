package androidx.media;

import android.os.Bundle;
import android.os.Parcelable;
import b3.C0376n1;
import b3.C0402y0;
import b3.M;
import b3.R1;
import com.google.android.gms.internal.measurement.L;

public final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7676a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f7677b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f7678c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f7679d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f7680e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f7681f;

    public /* synthetic */ g(C0402y0 y0Var, R1 r12, Bundle bundle, M m4, String str) {
        this.f7676a = 1;
        this.f7679d = y0Var;
        this.f7680e = r12;
        this.f7677b = bundle;
        this.f7681f = m4;
        this.f7678c = str;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r12 = this;
            int r0 = r12.f7676a
            switch(r0) {
                case 0: goto L_0x0132;
                case 1: goto L_0x0106;
                case 2: goto L_0x006e;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r12.f7677b
            com.google.android.gms.internal.measurement.L r0 = (com.google.android.gms.internal.measurement.L) r0
            java.lang.Object r1 = r12.f7679d
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = r12.f7678c
            java.lang.Object r3 = r12.f7681f
            b3.n1 r3 = (b3.C0376n1) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            b3.K r5 = r3.f8662e     // Catch:{ RemoteException -> 0x0037 }
            if (r5 != 0) goto L_0x0039
            java.lang.Object r5 = r3.f2148b     // Catch:{ RemoteException -> 0x0037 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ RemoteException -> 0x0037 }
            b3.Y r6 = r5.f8737f     // Catch:{ RemoteException -> 0x0037 }
            b3.C0389s0.l(r6)     // Catch:{ RemoteException -> 0x0037 }
            b3.W r6 = r6.f8421g     // Catch:{ RemoteException -> 0x0037 }
            java.lang.String r7 = "Failed to get conditional properties; not connected to service"
            r6.c(r2, r1, r7)     // Catch:{ RemoteException -> 0x0037 }
            b3.P1 r1 = r5.f8740i
        L_0x002e:
            b3.C0389s0.j(r1)
            r1.b0(r0, r4)
            goto L_0x0060
        L_0x0035:
            r1 = move-exception
            goto L_0x0061
        L_0x0037:
            r5 = move-exception
            goto L_0x0049
        L_0x0039:
            java.lang.Object r6 = r12.f7680e     // Catch:{ RemoteException -> 0x0037 }
            b3.R1 r6 = (b3.R1) r6     // Catch:{ RemoteException -> 0x0037 }
            java.util.List r5 = r5.y(r2, r1, r6)     // Catch:{ RemoteException -> 0x0037 }
            java.util.ArrayList r4 = b3.P1.c0(r5)     // Catch:{ RemoteException -> 0x0037 }
            r3.z()     // Catch:{ RemoteException -> 0x0037 }
            goto L_0x0059
        L_0x0049:
            java.lang.Object r6 = r3.f2148b     // Catch:{ all -> 0x0035 }
            b3.s0 r6 = (b3.C0389s0) r6     // Catch:{ all -> 0x0035 }
            b3.Y r6 = r6.f8737f     // Catch:{ all -> 0x0035 }
            b3.C0389s0.l(r6)     // Catch:{ all -> 0x0035 }
            b3.W r6 = r6.f8421g     // Catch:{ all -> 0x0035 }
            java.lang.String r7 = "Failed to get conditional properties; remote exception"
            r6.d(r7, r2, r1, r5)     // Catch:{ all -> 0x0035 }
        L_0x0059:
            java.lang.Object r1 = r3.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.P1 r1 = r1.f8740i
            goto L_0x002e
        L_0x0060:
            return
        L_0x0061:
            java.lang.Object r2 = r3.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.P1 r2 = r2.f8740i
            b3.C0389s0.j(r2)
            r2.b0(r0, r4)
            throw r1
        L_0x006e:
            java.lang.Object r0 = r12.f7679d
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            monitor-enter(r0)
            r1 = 0
            java.lang.Object r2 = r12.f7681f     // Catch:{ RemoteException -> 0x00a2 }
            b3.n1 r2 = (b3.C0376n1) r2     // Catch:{ RemoteException -> 0x00a2 }
            b3.K r3 = r2.f8662e     // Catch:{ RemoteException -> 0x00a2 }
            if (r3 != 0) goto L_0x00a4
            java.lang.Object r2 = r2.f2148b     // Catch:{ RemoteException -> 0x00a2 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ RemoteException -> 0x00a2 }
            b3.Y r2 = r2.f8737f     // Catch:{ RemoteException -> 0x00a2 }
            b3.C0389s0.l(r2)     // Catch:{ RemoteException -> 0x00a2 }
            b3.W r2 = r2.f8421g     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.String r3 = "(legacy) Failed to get conditional properties; not connected to service"
            java.lang.String r4 = r12.f7678c     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.Object r5 = r12.f7680e     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x00a2 }
            r2.d(r3, r1, r4, r5)     // Catch:{ RemoteException -> 0x00a2 }
            java.util.List r2 = java.util.Collections.emptyList()     // Catch:{ RemoteException -> 0x00a2 }
            r0.set(r2)     // Catch:{ RemoteException -> 0x00a2 }
            r0.notify()     // Catch:{ all -> 0x009e }
            monitor-exit(r0)     // Catch:{ all -> 0x009e }
            goto L_0x00fb
        L_0x009e:
            r1 = move-exception
            goto L_0x0104
        L_0x00a0:
            r1 = move-exception
            goto L_0x00fc
        L_0x00a2:
            r2 = move-exception
            goto L_0x00d4
        L_0x00a4:
            boolean r4 = android.text.TextUtils.isEmpty(r1)     // Catch:{ RemoteException -> 0x00a2 }
            if (r4 == 0) goto L_0x00bc
            java.lang.Object r4 = r12.f7677b     // Catch:{ RemoteException -> 0x00a2 }
            b3.R1 r4 = (b3.R1) r4     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.String r5 = r12.f7678c     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.Object r6 = r12.f7680e     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ RemoteException -> 0x00a2 }
            java.util.List r3 = r3.y(r5, r6, r4)     // Catch:{ RemoteException -> 0x00a2 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x00a2 }
            goto L_0x00c9
        L_0x00bc:
            java.lang.String r4 = r12.f7678c     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.Object r5 = r12.f7680e     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ RemoteException -> 0x00a2 }
            java.util.List r3 = r3.z(r1, r4, r5)     // Catch:{ RemoteException -> 0x00a2 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x00a2 }
        L_0x00c9:
            r2.z()     // Catch:{ RemoteException -> 0x00a2 }
            java.lang.Object r1 = r12.f7679d     // Catch:{ all -> 0x009e }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x009e }
        L_0x00d0:
            r1.notify()     // Catch:{ all -> 0x009e }
            goto L_0x00fa
        L_0x00d4:
            java.lang.Object r3 = r12.f7681f     // Catch:{ all -> 0x00a0 }
            b3.n1 r3 = (b3.C0376n1) r3     // Catch:{ all -> 0x00a0 }
            java.lang.Object r3 = r3.f2148b     // Catch:{ all -> 0x00a0 }
            b3.s0 r3 = (b3.C0389s0) r3     // Catch:{ all -> 0x00a0 }
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x00a0 }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x00a0 }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x00a0 }
            java.lang.String r4 = "(legacy) Failed to get conditional properties; remote exception"
            java.lang.String r5 = r12.f7678c     // Catch:{ all -> 0x00a0 }
            r3.d(r4, r1, r5, r2)     // Catch:{ all -> 0x00a0 }
            java.lang.Object r1 = r12.f7679d     // Catch:{ all -> 0x00a0 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x00a0 }
            java.util.List r2 = java.util.Collections.emptyList()     // Catch:{ all -> 0x00a0 }
            r1.set(r2)     // Catch:{ all -> 0x00a0 }
            java.lang.Object r1 = r12.f7679d     // Catch:{ all -> 0x009e }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x009e }
            goto L_0x00d0
        L_0x00fa:
            monitor-exit(r0)     // Catch:{ all -> 0x009e }
        L_0x00fb:
            return
        L_0x00fc:
            java.lang.Object r2 = r12.f7679d     // Catch:{ all -> 0x009e }
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2     // Catch:{ all -> 0x009e }
            r2.notify()     // Catch:{ all -> 0x009e }
            throw r1     // Catch:{ all -> 0x009e }
        L_0x0104:
            monitor-exit(r0)     // Catch:{ all -> 0x009e }
            throw r1
        L_0x0106:
            java.lang.Object r0 = r12.f7681f
            b3.M r0 = (b3.M) r0
            java.lang.Object r1 = r12.f7679d
            b3.y0 r1 = (b3.C0402y0) r1
            b3.K1 r1 = r1.f8814g
            r1.A()
            java.lang.Object r2 = r12.f7680e
            b3.R1 r2 = (b3.R1) r2
            java.lang.Object r3 = r12.f7677b
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.List r2 = r1.b0(r3, r2)
            r0.E(r2)     // Catch:{ RemoteException -> 0x0123 }
            goto L_0x0131
        L_0x0123:
            r0 = move-exception
            b3.Y r1 = r1.a()
            b3.W r1 = r1.f8421g
            java.lang.String r2 = r12.f7678c
            java.lang.String r3 = "Failed to return trigger URIs for app"
            r1.c(r2, r0, r3)
        L_0x0131:
            return
        L_0x0132:
            java.lang.Object r0 = r12.f7679d
            y1.e r0 = (y1.C1868e) r0
            java.lang.Object r0 = r0.f24377b
            android.os.Messenger r0 = (android.os.Messenger) r0
            android.os.IBinder r0 = r0.getBinder()
            java.lang.Object r1 = r12.f7681f
            y1.d r1 = (y1.C1867d) r1
            java.lang.Object r2 = r1.f24375b
            androidx.media.MediaBrowserServiceCompat r2 = (androidx.media.MediaBrowserServiceCompat) r2
            u.e r2 = r2.f7659b
            java.lang.Object r0 = r2.get(r0)
            androidx.media.a r0 = (androidx.media.a) r0
            if (r0 != 0) goto L_0x0152
            goto L_0x01c1
        L_0x0152:
            java.lang.Object r1 = r1.f24375b
            androidx.media.MediaBrowserServiceCompat r1 = (androidx.media.MediaBrowserServiceCompat) r1
            java.util.HashMap r2 = r0.f7663c
            java.lang.String r3 = r12.f7678c
            java.lang.Object r4 = r2.get(r3)
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L_0x0167
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0167:
            java.util.Iterator r5 = r4.iterator()
        L_0x016b:
            boolean r6 = r5.hasNext()
            java.lang.Object r7 = r12.f7680e
            android.os.IBinder r7 = (android.os.IBinder) r7
            java.lang.Object r8 = r12.f7677b
            android.os.Bundle r8 = (android.os.Bundle) r8
            if (r6 == 0) goto L_0x01c2
            java.lang.Object r6 = r5.next()
            U.b r6 = (U.b) r6
            java.lang.Object r9 = r6.f5512a
            if (r7 != r9) goto L_0x016b
            java.lang.Object r6 = r6.f5513b
            android.os.Bundle r6 = (android.os.Bundle) r6
            if (r8 != r6) goto L_0x018a
            goto L_0x01c1
        L_0x018a:
            java.lang.String r7 = "android.media.browse.extra.PAGE_SIZE"
            java.lang.String r9 = "android.media.browse.extra.PAGE"
            r10 = -1
            if (r8 != 0) goto L_0x019e
            int r8 = r6.getInt(r9, r10)
            if (r8 != r10) goto L_0x016b
            int r6 = r6.getInt(r7, r10)
            if (r6 != r10) goto L_0x016b
            goto L_0x01c1
        L_0x019e:
            if (r6 != 0) goto L_0x01ad
            int r6 = r8.getInt(r9, r10)
            if (r6 != r10) goto L_0x016b
            int r6 = r8.getInt(r7, r10)
            if (r6 != r10) goto L_0x016b
            goto L_0x01c1
        L_0x01ad:
            int r11 = r8.getInt(r9, r10)
            int r9 = r6.getInt(r9, r10)
            if (r11 != r9) goto L_0x016b
            int r8 = r8.getInt(r7, r10)
            int r6 = r6.getInt(r7, r10)
            if (r8 != r6) goto L_0x016b
        L_0x01c1:
            return
        L_0x01c2:
            U.b r5 = new U.b
            r5.<init>(r7, r8)
            r4.add(r5)
            r2.put(r3, r4)
            if (r8 != 0) goto L_0x01d3
            r1.b()
            goto L_0x01d6
        L_0x01d3:
            r1.b()
        L_0x01d6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "onLoadChildren must call detach() or sendResult() before returning for package="
            r2.<init>(r4)
            java.lang.String r0 = r0.f7661a
            r2.append(r0)
            java.lang.String r0 = " id="
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media.g.run():void");
    }

    public /* synthetic */ g(Object obj, Object obj2, String str, Object obj3, Parcelable parcelable, int i6) {
        this.f7676a = i6;
        this.f7681f = obj;
        this.f7679d = obj2;
        this.f7678c = str;
        this.f7680e = obj3;
        this.f7677b = parcelable;
    }

    public g(C0376n1 n1Var, String str, String str2, R1 r12, L l5) {
        this.f7676a = 3;
        this.f7678c = str;
        this.f7679d = str2;
        this.f7680e = r12;
        this.f7677b = l5;
        this.f7681f = n1Var;
    }
}
