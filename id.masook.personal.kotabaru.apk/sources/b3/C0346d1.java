package b3;

import com.google.android.gms.internal.measurement.L;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: b3.d1  reason: case insensitive filesystem */
public final class C0346d1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8531a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f8532b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f8533c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ R1 f8534d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f8535e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8536f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ Object f8537g;

    public C0346d1(C0376n1 n1Var, String str, String str2, R1 r12, boolean z9, L l5) {
        this.f8532b = str;
        this.f8533c = str2;
        this.f8534d = r12;
        this.f8535e = z9;
        this.f8537g = l5;
        this.f8536f = n1Var;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            int r0 = r10.f8531a
            switch(r0) {
                case 0: goto L_0x0095;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r10.f8537g
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
            monitor-enter(r0)
            r1 = 0
            b3.n1 r2 = r10.f8536f     // Catch:{ RemoteException -> 0x0035 }
            b3.K r3 = r2.f8662e     // Catch:{ RemoteException -> 0x0035 }
            if (r3 != 0) goto L_0x0037
            java.lang.Object r2 = r2.f2148b     // Catch:{ RemoteException -> 0x0035 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ RemoteException -> 0x0035 }
            b3.Y r2 = r2.f8737f     // Catch:{ RemoteException -> 0x0035 }
            b3.C0389s0.l(r2)     // Catch:{ RemoteException -> 0x0035 }
            b3.W r2 = r2.f8421g     // Catch:{ RemoteException -> 0x0035 }
            java.lang.String r3 = "(legacy) Failed to get user properties; not connected to service"
            java.lang.String r4 = r10.f8532b     // Catch:{ RemoteException -> 0x0035 }
            java.lang.String r5 = r10.f8533c     // Catch:{ RemoteException -> 0x0035 }
            r2.d(r3, r1, r4, r5)     // Catch:{ RemoteException -> 0x0035 }
            java.util.List r2 = java.util.Collections.emptyList()     // Catch:{ RemoteException -> 0x0035 }
            r0.set(r2)     // Catch:{ RemoteException -> 0x0035 }
            r0.notify()     // Catch:{ all -> 0x0031 }
            monitor-exit(r0)     // Catch:{ all -> 0x0031 }
            goto L_0x008a
        L_0x0031:
            r1 = move-exception
            goto L_0x0093
        L_0x0033:
            r1 = move-exception
            goto L_0x008b
        L_0x0035:
            r2 = move-exception
            goto L_0x0065
        L_0x0037:
            boolean r4 = android.text.TextUtils.isEmpty(r1)     // Catch:{ RemoteException -> 0x0035 }
            if (r4 == 0) goto L_0x004d
            b3.R1 r4 = r10.f8534d     // Catch:{ RemoteException -> 0x0035 }
            java.lang.String r5 = r10.f8532b     // Catch:{ RemoteException -> 0x0035 }
            java.lang.String r6 = r10.f8533c     // Catch:{ RemoteException -> 0x0035 }
            boolean r7 = r10.f8535e     // Catch:{ RemoteException -> 0x0035 }
            java.util.List r3 = r3.G(r5, r6, r7, r4)     // Catch:{ RemoteException -> 0x0035 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x0035 }
            goto L_0x005a
        L_0x004d:
            java.lang.String r4 = r10.f8532b     // Catch:{ RemoteException -> 0x0035 }
            java.lang.String r5 = r10.f8533c     // Catch:{ RemoteException -> 0x0035 }
            boolean r6 = r10.f8535e     // Catch:{ RemoteException -> 0x0035 }
            java.util.List r3 = r3.j(r1, r4, r5, r6)     // Catch:{ RemoteException -> 0x0035 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x0035 }
        L_0x005a:
            r2.z()     // Catch:{ RemoteException -> 0x0035 }
            java.lang.Object r1 = r10.f8537g     // Catch:{ all -> 0x0031 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x0031 }
        L_0x0061:
            r1.notify()     // Catch:{ all -> 0x0031 }
            goto L_0x0089
        L_0x0065:
            b3.n1 r3 = r10.f8536f     // Catch:{ all -> 0x0033 }
            java.lang.Object r3 = r3.f2148b     // Catch:{ all -> 0x0033 }
            b3.s0 r3 = (b3.C0389s0) r3     // Catch:{ all -> 0x0033 }
            b3.Y r3 = r3.f8737f     // Catch:{ all -> 0x0033 }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x0033 }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x0033 }
            java.lang.String r4 = "(legacy) Failed to get user properties; remote exception"
            java.lang.String r5 = r10.f8532b     // Catch:{ all -> 0x0033 }
            r3.d(r4, r1, r5, r2)     // Catch:{ all -> 0x0033 }
            java.lang.Object r1 = r10.f8537g     // Catch:{ all -> 0x0033 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x0033 }
            java.util.List r2 = java.util.Collections.emptyList()     // Catch:{ all -> 0x0033 }
            r1.set(r2)     // Catch:{ all -> 0x0033 }
            java.lang.Object r1 = r10.f8537g     // Catch:{ all -> 0x0031 }
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1     // Catch:{ all -> 0x0031 }
            goto L_0x0061
        L_0x0089:
            monitor-exit(r0)     // Catch:{ all -> 0x0031 }
        L_0x008a:
            return
        L_0x008b:
            java.lang.Object r2 = r10.f8537g     // Catch:{ all -> 0x0031 }
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2     // Catch:{ all -> 0x0031 }
            r2.notify()     // Catch:{ all -> 0x0031 }
            throw r1     // Catch:{ all -> 0x0031 }
        L_0x0093:
            monitor-exit(r0)     // Catch:{ all -> 0x0031 }
            throw r1
        L_0x0095:
            java.lang.String r0 = r10.f8532b
            java.lang.Object r1 = r10.f8537g
            com.google.android.gms.internal.measurement.L r1 = (com.google.android.gms.internal.measurement.L) r1
            b3.n1 r2 = r10.f8536f
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            b3.K r4 = r2.f8662e     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            java.lang.String r5 = r10.f8533c
            java.lang.Object r6 = r2.f2148b
            b3.s0 r6 = (b3.C0389s0) r6
            if (r4 != 0) goto L_0x00c7
            b3.Y r4 = r6.f8737f     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            b3.C0389s0.l(r4)     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            b3.W r4 = r4.f8421g     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            java.lang.String r7 = "Failed to get user properties; not connected to service"
            r4.c(r0, r5, r7)     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            b3.P1 r0 = r6.f8740i
            b3.C0389s0.j(r0)
            r0.a0(r1, r3)
            goto L_0x0133
        L_0x00c2:
            r4 = move-exception
            goto L_0x011a
        L_0x00c4:
            r0 = move-exception
            goto L_0x0134
        L_0x00c7:
            b3.R1 r7 = r10.f8534d     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            boolean r8 = r10.f8535e     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            java.util.List r4 = r4.G(r0, r5, r8, r7)     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            android.os.Bundle r5 = new android.os.Bundle     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            r5.<init>()     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            if (r4 != 0) goto L_0x00d7
            goto L_0x0109
        L_0x00d7:
            java.util.Iterator r4 = r4.iterator()     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
        L_0x00db:
            boolean r7 = r4.hasNext()     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            if (r7 == 0) goto L_0x0109
            java.lang.Object r7 = r4.next()     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            b3.M1 r7 = (b3.M1) r7     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            java.lang.String r8 = r7.f8284e     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            java.lang.String r9 = r7.f8281b
            if (r8 == 0) goto L_0x00f1
            r5.putString(r9, r8)     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            goto L_0x00db
        L_0x00f1:
            java.lang.Long r8 = r7.f8283d     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            if (r8 == 0) goto L_0x00fd
            long r7 = r8.longValue()     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            r5.putLong(r9, r7)     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            goto L_0x00db
        L_0x00fd:
            java.lang.Double r7 = r7.f8286g     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            if (r7 == 0) goto L_0x00db
            double r7 = r7.doubleValue()     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            r5.putDouble(r9, r7)     // Catch:{ RemoteException -> 0x00c2, all -> 0x00c4 }
            goto L_0x00db
        L_0x0109:
            r2.z()     // Catch:{ RemoteException -> 0x0118 }
            b3.P1 r0 = r6.f8740i
        L_0x010e:
            b3.C0389s0.j(r0)
            r0.a0(r1, r5)
            goto L_0x0133
        L_0x0115:
            r0 = move-exception
            r3 = r5
            goto L_0x0134
        L_0x0118:
            r3 = move-exception
            goto L_0x011c
        L_0x011a:
            r5 = r3
            r3 = r4
        L_0x011c:
            java.lang.Object r4 = r2.f2148b     // Catch:{ all -> 0x0115 }
            b3.s0 r4 = (b3.C0389s0) r4     // Catch:{ all -> 0x0115 }
            b3.Y r4 = r4.f8737f     // Catch:{ all -> 0x0115 }
            b3.C0389s0.l(r4)     // Catch:{ all -> 0x0115 }
            b3.W r4 = r4.f8421g     // Catch:{ all -> 0x0115 }
            java.lang.String r6 = "Failed to get user properties; remote exception"
            r4.c(r0, r3, r6)     // Catch:{ all -> 0x0115 }
            java.lang.Object r0 = r2.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P1 r0 = r0.f8740i
            goto L_0x010e
        L_0x0133:
            return
        L_0x0134:
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.P1 r2 = r2.f8740i
            b3.C0389s0.j(r2)
            r2.a0(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0346d1.run():void");
    }

    public C0346d1(C0376n1 n1Var, AtomicReference atomicReference, String str, String str2, R1 r12, boolean z9) {
        this.f8537g = atomicReference;
        this.f8532b = str;
        this.f8533c = str2;
        this.f8534d = r12;
        this.f8535e = z9;
        this.f8536f = n1Var;
    }
}
