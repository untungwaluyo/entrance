package b3;

import J2.a;
import java.util.Objects;

/* renamed from: b3.g1  reason: case insensitive filesystem */
public final class C0355g1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8568a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ R1 f8569b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f8570c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0376n1 f8571d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a f8572e;

    public /* synthetic */ C0355g1(C0376n1 n1Var, R1 r12, boolean z9, a aVar, int i6) {
        this.f8568a = i6;
        this.f8569b = r12;
        this.f8570c = z9;
        this.f8572e = aVar;
        this.f8571d = n1Var;
    }

    public final void run() {
        M1 m12;
        C0397w wVar;
        C0347e eVar;
        switch (this.f8568a) {
            case 0:
                C0376n1 n1Var = this.f8571d;
                K k2 = n1Var.f8662e;
                if (k2 == null) {
                    Y y8 = ((C0389s0) n1Var.f2148b).f8737f;
                    C0389s0.l(y8);
                    y8.f8421g.a("Discarding data. Failed to set user property");
                    return;
                }
                R1 r12 = this.f8569b;
                if (this.f8570c) {
                    m12 = null;
                } else {
                    m12 = (M1) this.f8572e;
                }
                n1Var.E(k2, m12, r12);
                n1Var.z();
                return;
            case 1:
                C0376n1 n1Var2 = this.f8571d;
                K k5 = n1Var2.f8662e;
                if (k5 == null) {
                    Y y9 = ((C0389s0) n1Var2.f2148b).f8737f;
                    C0389s0.l(y9);
                    y9.f8421g.a("Discarding data. Failed to send event to service");
                    return;
                }
                R1 r13 = this.f8569b;
                if (this.f8570c) {
                    wVar = null;
                } else {
                    wVar = (C0397w) this.f8572e;
                }
                n1Var2.E(k5, wVar, r13);
                n1Var2.z();
                return;
            default:
                C0376n1 n1Var3 = this.f8571d;
                K k9 = n1Var3.f8662e;
                if (k9 == null) {
                    Y y10 = ((C0389s0) n1Var3.f2148b).f8737f;
                    C0389s0.l(y10);
                    y10.f8421g.a("Discarding data. Failed to send conditional user property to service");
                    return;
                }
                R1 r14 = this.f8569b;
                if (this.f8570c) {
                    eVar = null;
                } else {
                    eVar = (C0347e) this.f8572e;
                }
                n1Var3.E(k9, eVar, r14);
                n1Var3.z();
                return;
        }
    }

    public C0355g1(C0376n1 n1Var, R1 r12, boolean z9, C0347e eVar) {
        this.f8568a = 2;
        this.f8569b = r12;
        this.f8570c = z9;
        this.f8572e = eVar;
        Objects.requireNonNull(n1Var);
        this.f8571d = n1Var;
    }
}
