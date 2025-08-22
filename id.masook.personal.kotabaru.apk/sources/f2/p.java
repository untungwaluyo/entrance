package F2;

import I2.A;
import I2.C;
import I2.D;
import K5.e;
import P2.b;
import U2.a;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

public abstract class p {

    /* renamed from: a  reason: collision with root package name */
    public static final l f1166a = new l(m.R("0\u0004C0\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000ÂàFdJ00"), 2);

    /* renamed from: b  reason: collision with root package name */
    public static final l f1167b = new l(m.R("0\u0004¨0\u0003 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ¸l}ÓNõ0"), 3);

    /* renamed from: c  reason: collision with root package name */
    public static volatile C f1168c;

    /* renamed from: d  reason: collision with root package name */
    public static final Object f1169d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static Context f1170e;

    static {
        new l(m.R("0\u0005È0\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010e\bsù/Qí"), 0);
        new l(m.R("0\u0006\u00040\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²­×árÊkì"), 1);
    }

    public static synchronized void a(Context context) {
        synchronized (p.class) {
            if (f1170e != null) {
                return;
            }
            if (context != null) {
                f1170e = context.getApplicationContext();
            }
        }
    }

    public static s b(String str, n nVar, boolean z9, boolean z10) {
        try {
            c();
            D.g(f1170e);
            try {
                C c9 = f1168c;
                b bVar = new b(f1170e.getPackageManager());
                A a3 = (A) c9;
                Parcel g5 = a3.g();
                int i6 = a.f5568a;
                boolean z11 = true;
                g5.writeInt(1);
                int E9 = e.E(g5, 20293);
                e.B(g5, 1, str);
                e.z(g5, 2, nVar);
                e.G(g5, 3, 4);
                g5.writeInt(z9 ? 1 : 0);
                e.G(g5, 4, 4);
                g5.writeInt(z10 ? 1 : 0);
                e.F(g5, E9);
                a.c(g5, bVar);
                Parcel d9 = a3.d(g5, 5);
                if (d9.readInt() == 0) {
                    z11 = false;
                }
                d9.recycle();
                if (z11) {
                    return s.f1176c;
                }
                return new r(new k(z9, str, nVar));
            } catch (RemoteException e9) {
                return new s(false, "module call", e9);
            }
        } catch (Q2.a e10) {
            return new s(false, "module init: ".concat(String.valueOf(e10.getMessage())), e10);
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r3v2, types: [S2.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c() {
        /*
            I2.C r0 = f1168c
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            android.content.Context r0 = f1170e
            I2.D.g(r0)
            java.lang.Object r0 = f1169d
            monitor-enter(r0)
            I2.C r1 = f1168c     // Catch:{ all -> 0x003f }
            if (r1 != 0) goto L_0x0041
            android.content.Context r1 = f1170e     // Catch:{ all -> 0x003f }
            d4.b r2 = Q2.d.f4752d     // Catch:{ all -> 0x003f }
            java.lang.String r3 = "com.google.android.gms.googlecertificates"
            Q2.d r1 = Q2.d.c(r1, r2, r3)     // Catch:{ all -> 0x003f }
            java.lang.String r2 = "com.google.android.gms.common.GoogleCertificatesImpl"
            android.os.IBinder r1 = r1.b(r2)     // Catch:{ all -> 0x003f }
            int r2 = I2.B.f2435h     // Catch:{ all -> 0x003f }
            if (r1 != 0) goto L_0x0027
            r1 = 0
            goto L_0x003c
        L_0x0027:
            java.lang.String r2 = "com.google.android.gms.common.internal.IGoogleCertificatesApi"
            android.os.IInterface r3 = r1.queryLocalInterface(r2)     // Catch:{ all -> 0x003f }
            boolean r4 = r3 instanceof I2.C     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0035
            r1 = r3
            I2.C r1 = (I2.C) r1     // Catch:{ all -> 0x003f }
            goto L_0x003c
        L_0x0035:
            I2.A r3 = new I2.A     // Catch:{ all -> 0x003f }
            r4 = 1
            r3.<init>(r1, r2, r4)     // Catch:{ all -> 0x003f }
            r1 = r3
        L_0x003c:
            f1168c = r1     // Catch:{ all -> 0x003f }
            goto L_0x0041
        L_0x003f:
            r1 = move-exception
            goto L_0x0043
        L_0x0041:
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            return
        L_0x0043:
            monitor-exit(r0)     // Catch:{ all -> 0x003f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.p.c():void");
    }
}
