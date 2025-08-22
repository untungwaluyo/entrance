package b3;

import E2.e;
import F2.b;
import F2.f;
import I2.C0070b;
import I2.C0071c;
import I2.C0073e;
import I2.D;
import I2.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.Looper;
import java.util.Objects;

/* renamed from: b3.m1  reason: case insensitive filesystem */
public final class C0373m1 implements ServiceConnection, C0070b, C0071c {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f8652a;

    /* renamed from: b  reason: collision with root package name */
    public volatile U f8653b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8654c;

    public C0373m1(C0376n1 n1Var) {
        Objects.requireNonNull(n1Var);
        this.f8654c = n1Var;
    }

    public final void a() {
        C0376n1 n1Var = this.f8654c;
        n1Var.m();
        Context context = ((C0389s0) n1Var.f2148b).f8732a;
        synchronized (this) {
            try {
                if (this.f8652a) {
                    Y y8 = ((C0389s0) this.f8654c.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.f8428o.a("Connection attempt already in progress");
                } else if (this.f8653b == null || (!this.f8653b.g() && !this.f8653b.a())) {
                    this.f8653b = new C0073e(context, Looper.getMainLooper(), O.a(context), f.f1144b, 93, this, this, (String) null);
                    Y y9 = ((C0389s0) this.f8654c.f2148b).f8737f;
                    C0389s0.l(y9);
                    y9.f8428o.a("Connecting to remote service");
                    this.f8652a = true;
                    D.g(this.f8653b);
                    this.f8653b.n();
                } else {
                    Y y10 = ((C0389s0) this.f8654c.f2148b).f8737f;
                    C0389s0.l(y10);
                    y10.f8428o.a("Already awaiting connection attempt");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(int i6) {
        C0389s0 s0Var = (C0389s0) this.f8654c.f2148b;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.r();
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8427n.a("Service connection suspended");
        C0381p0 p0Var2 = s0Var.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.v(new e(this));
    }

    public final void e() {
        C0381p0 p0Var = ((C0389s0) this.f8654c.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.r();
        synchronized (this) {
            try {
                D.g(this.f8653b);
                C0381p0 p0Var2 = ((C0389s0) this.f8654c.f2148b).f8738g;
                C0389s0.l(p0Var2);
                p0Var2.v(new C0364j1(this, (K) this.f8653b.t(), 1));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f8653b = null;
                this.f8652a = false;
            }
        }
    }

    public final void g(b bVar) {
        C0376n1 n1Var = this.f8654c;
        C0381p0 p0Var = ((C0389s0) n1Var.f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.r();
        Y y8 = ((C0389s0) n1Var.f2148b).f8737f;
        if (y8 == null || !y8.f8838c) {
            y8 = null;
        }
        if (y8 != null) {
            y8.f8428o.b(bVar, "Service connection failed");
        }
        synchronized (this) {
            this.f8652a = false;
            this.f8653b = null;
        }
        C0381p0 p0Var2 = ((C0389s0) this.f8654c.f2148b).f8738g;
        C0389s0.l(p0Var2);
        p0Var2.v(new C0367k1(this, bVar));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r5 = ((b3.C0389s0) r3.f8654c.f2148b).f8737f;
        b3.C0389s0.l(r5);
        r5.f8421g.a("Service connect failed to get IMeasurementService");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0072 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
        /*
            r3 = this;
            b3.n1 r4 = r3.f8654c
            java.lang.Object r4 = r4.f2148b
            b3.s0 r4 = (b3.C0389s0) r4
            b3.p0 r4 = r4.f8738g
            b3.C0389s0.l(r4)
            r4.r()
            monitor-enter(r3)
            r4 = 0
            if (r5 != 0) goto L_0x002b
            r3.f8652a = r4     // Catch:{ all -> 0x0028 }
            b3.n1 r4 = r3.f8654c     // Catch:{ all -> 0x0028 }
            java.lang.Object r4 = r4.f2148b     // Catch:{ all -> 0x0028 }
            b3.s0 r4 = (b3.C0389s0) r4     // Catch:{ all -> 0x0028 }
            b3.Y r4 = r4.f8737f     // Catch:{ all -> 0x0028 }
            b3.C0389s0.l(r4)     // Catch:{ all -> 0x0028 }
            b3.W r4 = r4.f8421g     // Catch:{ all -> 0x0028 }
            java.lang.String r5 = "Service connected with null binder"
            r4.a(r5)     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            return
        L_0x0028:
            r4 = move-exception
            goto L_0x00b0
        L_0x002b:
            r0 = 0
            java.lang.String r1 = r5.getInterfaceDescriptor()     // Catch:{ RemoteException -> 0x0072 }
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IMeasurementService"
            boolean r2 = r2.equals(r1)     // Catch:{ RemoteException -> 0x0072 }
            if (r2 == 0) goto L_0x005f
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IMeasurementService"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)     // Catch:{ RemoteException -> 0x0072 }
            boolean r2 = r1 instanceof b3.K     // Catch:{ RemoteException -> 0x0072 }
            if (r2 == 0) goto L_0x0046
            b3.K r1 = (b3.K) r1     // Catch:{ RemoteException -> 0x0072 }
        L_0x0044:
            r0 = r1
            goto L_0x004c
        L_0x0046:
            b3.I r1 = new b3.I     // Catch:{ RemoteException -> 0x0072 }
            r1.<init>(r5)     // Catch:{ RemoteException -> 0x0072 }
            goto L_0x0044
        L_0x004c:
            b3.n1 r5 = r3.f8654c     // Catch:{ RemoteException -> 0x0072 }
            java.lang.Object r5 = r5.f2148b     // Catch:{ RemoteException -> 0x0072 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ RemoteException -> 0x0072 }
            b3.Y r5 = r5.f8737f     // Catch:{ RemoteException -> 0x0072 }
            b3.C0389s0.l(r5)     // Catch:{ RemoteException -> 0x0072 }
            b3.W r5 = r5.f8428o     // Catch:{ RemoteException -> 0x0072 }
            java.lang.String r1 = "Bound to IMeasurementService interface"
            r5.a(r1)     // Catch:{ RemoteException -> 0x0072 }
            goto L_0x0084
        L_0x005f:
            b3.n1 r5 = r3.f8654c     // Catch:{ RemoteException -> 0x0072 }
            java.lang.Object r5 = r5.f2148b     // Catch:{ RemoteException -> 0x0072 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ RemoteException -> 0x0072 }
            b3.Y r5 = r5.f8737f     // Catch:{ RemoteException -> 0x0072 }
            b3.C0389s0.l(r5)     // Catch:{ RemoteException -> 0x0072 }
            b3.W r5 = r5.f8421g     // Catch:{ RemoteException -> 0x0072 }
            java.lang.String r2 = "Got binder with a wrong descriptor"
            r5.b(r1, r2)     // Catch:{ RemoteException -> 0x0072 }
            goto L_0x0084
        L_0x0072:
            b3.n1 r5 = r3.f8654c     // Catch:{ all -> 0x0028 }
            java.lang.Object r5 = r5.f2148b     // Catch:{ all -> 0x0028 }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ all -> 0x0028 }
            b3.Y r5 = r5.f8737f     // Catch:{ all -> 0x0028 }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x0028 }
            b3.W r5 = r5.f8421g     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Service connect failed to get IMeasurementService"
            r5.a(r1)     // Catch:{ all -> 0x0028 }
        L_0x0084:
            if (r0 != 0) goto L_0x009a
            r3.f8652a = r4     // Catch:{ all -> 0x0028 }
            L2.a r4 = L2.a.b()     // Catch:{ IllegalArgumentException -> 0x00ae }
            b3.n1 r5 = r3.f8654c     // Catch:{ IllegalArgumentException -> 0x00ae }
            java.lang.Object r0 = r5.f2148b     // Catch:{ IllegalArgumentException -> 0x00ae }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ IllegalArgumentException -> 0x00ae }
            android.content.Context r0 = r0.f8732a     // Catch:{ IllegalArgumentException -> 0x00ae }
            b3.m1 r5 = r5.f8661d     // Catch:{ IllegalArgumentException -> 0x00ae }
            r4.c(r0, r5)     // Catch:{ IllegalArgumentException -> 0x00ae }
            goto L_0x00ae
        L_0x009a:
            b3.n1 r4 = r3.f8654c     // Catch:{ all -> 0x0028 }
            java.lang.Object r4 = r4.f2148b     // Catch:{ all -> 0x0028 }
            b3.s0 r4 = (b3.C0389s0) r4     // Catch:{ all -> 0x0028 }
            b3.p0 r4 = r4.f8738g     // Catch:{ all -> 0x0028 }
            b3.C0389s0.l(r4)     // Catch:{ all -> 0x0028 }
            b3.j1 r5 = new b3.j1     // Catch:{ all -> 0x0028 }
            r1 = 0
            r5.<init>(r3, r0, r1)     // Catch:{ all -> 0x0028 }
            r4.v(r5)     // Catch:{ all -> 0x0028 }
        L_0x00ae:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            return
        L_0x00b0:
            monitor-exit(r3)     // Catch:{ all -> 0x0028 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0373m1.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        C0389s0 s0Var = (C0389s0) this.f8654c.f2148b;
        C0381p0 p0Var = s0Var.f8738g;
        C0389s0.l(p0Var);
        p0Var.r();
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        y8.f8427n.a("Service disconnected");
        C0381p0 p0Var2 = s0Var.f8738g;
        C0389s0.l(p0Var2);
        p0Var2.v(new C0367k1((Object) this, (Object) componentName, 0));
    }
}
