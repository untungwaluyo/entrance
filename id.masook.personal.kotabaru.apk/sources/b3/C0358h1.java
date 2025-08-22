package b3;

import J2.a;
import android.os.RemoteException;
import java.util.Objects;

/* renamed from: b3.h1  reason: case insensitive filesystem */
public final class C0358h1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8605a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R1 f8606b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8607c;

    public /* synthetic */ C0358h1(C0376n1 n1Var, R1 r12, int i6) {
        this.f8605a = i6;
        this.f8606b = r12;
        this.f8607c = n1Var;
    }

    public final void run() {
        switch (this.f8605a) {
            case 0:
                C0376n1 n1Var = this.f8607c;
                K k2 = n1Var.f8662e;
                C0389s0 s0Var = (C0389s0) n1Var.f2148b;
                if (k2 == null) {
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8421g.a("Failed to reset data on the service: not connected to service");
                    return;
                }
                try {
                    k2.K(this.f8606b);
                } catch (RemoteException e9) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.f8421g.b(e9, "Failed to reset data on the service: remote exception");
                }
                n1Var.z();
                return;
            case 1:
                C0376n1 n1Var2 = this.f8607c;
                K k5 = n1Var2.f8662e;
                C0389s0 s0Var2 = (C0389s0) n1Var2.f2148b;
                if (k5 == null) {
                    Y y10 = s0Var2.f8737f;
                    C0389s0.l(y10);
                    y10.f8421g.a("Discarding data. Failed to send app launch");
                    return;
                }
                try {
                    R1 r12 = this.f8606b;
                    C0353g gVar = s0Var2.f8735d;
                    G g5 = H.f8159d1;
                    if (gVar.w((String) null, g5)) {
                        n1Var2.E(k5, (a) null, r12);
                    }
                    k5.J(r12);
                    s0Var2.n().r();
                    s0Var2.f8735d.w((String) null, g5);
                    n1Var2.E(k5, (a) null, r12);
                    n1Var2.z();
                    return;
                } catch (RemoteException e10) {
                    Y y11 = s0Var2.f8737f;
                    C0389s0.l(y11);
                    y11.f8421g.b(e10, "Failed to send app launch to the service");
                    return;
                }
            case 2:
                C0376n1 n1Var3 = this.f8607c;
                K k9 = n1Var3.f8662e;
                C0389s0 s0Var3 = (C0389s0) n1Var3.f2148b;
                if (k9 == null) {
                    Y y12 = s0Var3.f8737f;
                    C0389s0.l(y12);
                    y12.j.a("Failed to send app backgrounded");
                    return;
                }
                try {
                    k9.H(this.f8606b);
                    n1Var3.z();
                    return;
                } catch (RemoteException e11) {
                    Y y13 = s0Var3.f8737f;
                    C0389s0.l(y13);
                    y13.f8421g.b(e11, "Failed to send app backgrounded to the service");
                    return;
                }
            case 3:
                C0376n1 n1Var4 = this.f8607c;
                K k10 = n1Var4.f8662e;
                C0389s0 s0Var4 = (C0389s0) n1Var4.f2148b;
                if (k10 == null) {
                    Y y14 = s0Var4.f8737f;
                    C0389s0.l(y14);
                    y14.f8421g.a("Failed to send measurementEnabled to service");
                    return;
                }
                try {
                    k10.v(this.f8606b);
                    n1Var4.z();
                    return;
                } catch (RemoteException e12) {
                    Y y15 = s0Var4.f8737f;
                    C0389s0.l(y15);
                    y15.f8421g.b(e12, "Failed to send measurementEnabled to the service");
                    return;
                }
            default:
                C0376n1 n1Var5 = this.f8607c;
                K k11 = n1Var5.f8662e;
                C0389s0 s0Var5 = (C0389s0) n1Var5.f2148b;
                if (k11 == null) {
                    Y y16 = s0Var5.f8737f;
                    C0389s0.l(y16);
                    y16.f8421g.a("Failed to send consent settings to service");
                    return;
                }
                try {
                    k11.w(this.f8606b);
                    n1Var5.z();
                    return;
                } catch (RemoteException e13) {
                    Y y17 = s0Var5.f8737f;
                    C0389s0.l(y17);
                    y17.f8421g.b(e13, "Failed to send consent settings to the service");
                    return;
                }
        }
    }

    public C0358h1(C0376n1 n1Var, R1 r12) {
        this.f8605a = 4;
        this.f8606b = r12;
        Objects.requireNonNull(n1Var);
        this.f8607c = n1Var;
    }
}
