package D1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.util.Log;
import b3.C0360i0;
import b3.C0389s0;
import b3.Y;
import com.microsoft.clarity.g.A;
import java.util.Objects;

public final class b implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f605a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f606b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f607c;

    public b(c cVar, A a3) {
        this.f607c = cVar;
        this.f606b = a3;
    }

    /* JADX WARNING: type inference failed for: r1v7, types: [S2.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
        /*
            r3 = this;
            java.lang.String r4 = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"
            java.lang.Object r0 = r3.f607c
            int r1 = r3.f605a
            switch(r1) {
                case 0: goto L_0x006d;
                default: goto L_0x0009;
            }
        L_0x0009:
            b3.i0 r0 = (b3.C0360i0) r0
            if (r5 == 0) goto L_0x005e
            int r1 = com.google.android.gms.internal.measurement.A.f13193g     // Catch:{ RuntimeException -> 0x0031 }
            android.os.IInterface r1 = r5.queryLocalInterface(r4)     // Catch:{ RuntimeException -> 0x0031 }
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.B     // Catch:{ RuntimeException -> 0x0031 }
            if (r2 == 0) goto L_0x001a
            com.google.android.gms.internal.measurement.B r1 = (com.google.android.gms.internal.measurement.B) r1     // Catch:{ RuntimeException -> 0x0031 }
            goto L_0x0020
        L_0x001a:
            com.google.android.gms.internal.measurement.z r1 = new com.google.android.gms.internal.measurement.z     // Catch:{ RuntimeException -> 0x0031 }
            r2 = 3
            r1.<init>(r5, r4, r2)     // Catch:{ RuntimeException -> 0x0031 }
        L_0x0020:
            if (r1 != 0) goto L_0x0033
            b3.s0 r4 = r0.f8610b     // Catch:{ RuntimeException -> 0x0031 }
            b3.Y r4 = r4.f8737f     // Catch:{ RuntimeException -> 0x0031 }
            b3.C0389s0.l(r4)     // Catch:{ RuntimeException -> 0x0031 }
            b3.W r4 = r4.j     // Catch:{ RuntimeException -> 0x0031 }
            java.lang.String r5 = "Install Referrer Service implementation was not found"
            r4.a(r5)     // Catch:{ RuntimeException -> 0x0031 }
            goto L_0x006c
        L_0x0031:
            r4 = move-exception
            goto L_0x004f
        L_0x0033:
            b3.s0 r4 = r0.f8610b     // Catch:{ RuntimeException -> 0x0031 }
            b3.Y r5 = r4.f8737f     // Catch:{ RuntimeException -> 0x0031 }
            b3.C0389s0.l(r5)     // Catch:{ RuntimeException -> 0x0031 }
            b3.W r5 = r5.f8428o     // Catch:{ RuntimeException -> 0x0031 }
            java.lang.String r2 = "Install Referrer Service connected"
            r5.a(r2)     // Catch:{ RuntimeException -> 0x0031 }
            b3.p0 r4 = r4.f8738g     // Catch:{ RuntimeException -> 0x0031 }
            b3.C0389s0.l(r4)     // Catch:{ RuntimeException -> 0x0031 }
            U3.a r5 = new U3.a     // Catch:{ RuntimeException -> 0x0031 }
            r5.<init>((D1.b) r3, (com.google.android.gms.internal.measurement.B) r1, (D1.b) r3)     // Catch:{ RuntimeException -> 0x0031 }
            r4.v(r5)     // Catch:{ RuntimeException -> 0x0031 }
            goto L_0x006c
        L_0x004f:
            b3.s0 r5 = r0.f8610b
            b3.Y r5 = r5.f8737f
            b3.C0389s0.l(r5)
            java.lang.String r0 = "Exception occurred while calling Install Referrer API"
            b3.W r5 = r5.j
            r5.b(r4, r0)
            goto L_0x006c
        L_0x005e:
            b3.s0 r4 = r0.f8610b
            b3.Y r4 = r4.f8737f
            b3.C0389s0.l(r4)
            java.lang.String r5 = "Install Referrer connection returned with null binder"
            b3.W r4 = r4.j
            r4.a(r5)
        L_0x006c:
            return
        L_0x006d:
            java.lang.String r1 = "InstallReferrerClient"
            r2 = 2
            android.util.Log.isLoggable(r1, r2)
            int r1 = A2.b.f27g
            if (r5 != 0) goto L_0x0079
            r4 = 0
            goto L_0x0089
        L_0x0079:
            android.os.IInterface r4 = r5.queryLocalInterface(r4)
            boolean r1 = r4 instanceof A2.c
            if (r1 == 0) goto L_0x0084
            A2.c r4 = (A2.c) r4
            goto L_0x0089
        L_0x0084:
            A2.a r4 = new A2.a
            r4.<init>(r5)
        L_0x0089:
            D1.c r0 = (D1.c) r0
            r0.f610c = r4
            r0.f608a = r2
            java.lang.Object r4 = r3.f606b
            com.microsoft.clarity.g.A r4 = (com.microsoft.clarity.g.A) r4
            r5 = 0
            r4.onInstallReferrerSetupFinished(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.b.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f605a) {
            case 0:
                Log.isLoggable("InstallReferrerClient", 5);
                c cVar = (c) this.f607c;
                cVar.f610c = null;
                cVar.f608a = 0;
                ((A) this.f606b).onInstallReferrerServiceDisconnected();
                return;
            default:
                Y y8 = ((C0360i0) this.f607c).f8610b.f8737f;
                C0389s0.l(y8);
                y8.f8428o.a("Install Referrer Service disconnected");
                return;
        }
    }

    public b(C0360i0 i0Var, String str) {
        Objects.requireNonNull(i0Var);
        this.f607c = i0Var;
        this.f606b = str;
    }
}
