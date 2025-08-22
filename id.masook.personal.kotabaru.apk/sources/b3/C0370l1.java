package b3;

import android.os.RemoteException;

/* renamed from: b3.l1  reason: case insensitive filesystem */
public final /* synthetic */ class C0370l1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8645a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8646b;

    public /* synthetic */ C0370l1(C0376n1 n1Var, int i6) {
        this.f8645a = i6;
        this.f8646b = n1Var;
    }

    public final void run() {
        switch (this.f8645a) {
            case 0:
                this.f8646b.s();
                return;
            case 1:
                C0376n1 n1Var = this.f8646b;
                K k2 = n1Var.f8662e;
                C0389s0 s0Var = (C0389s0) n1Var.f2148b;
                if (k2 == null) {
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8421g.a("Failed to send Dma consent settings to service");
                    return;
                }
                try {
                    k2.B(n1Var.C(false));
                    n1Var.z();
                    return;
                } catch (RemoteException e9) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.f8421g.b(e9, "Failed to send Dma consent settings to the service");
                    return;
                }
            default:
                C0376n1 n1Var2 = this.f8646b;
                K k5 = n1Var2.f8662e;
                C0389s0 s0Var2 = (C0389s0) n1Var2.f2148b;
                if (k5 == null) {
                    Y y10 = s0Var2.f8737f;
                    C0389s0.l(y10);
                    y10.f8421g.a("Failed to send storage consent settings to service");
                    return;
                }
                try {
                    k5.C(n1Var2.C(false));
                    n1Var2.z();
                    return;
                } catch (RemoteException e10) {
                    Y y11 = s0Var2.f8737f;
                    C0389s0.l(y11);
                    y11.f8421g.b(e10, "Failed to send storage consent settings to the service");
                    return;
                }
        }
    }
}
