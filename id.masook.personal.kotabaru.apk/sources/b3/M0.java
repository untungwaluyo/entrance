package b3;

import I0.N;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class M0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8277a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f8278b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ R0 f8279c;

    public /* synthetic */ M0(R0 r02, AtomicReference atomicReference, int i6, boolean z9) {
        this.f8277a = i6;
        this.f8279c = r02;
        this.f8278b = atomicReference;
    }

    private final void a() {
        AtomicReference atomicReference = this.f8278b;
        synchronized (atomicReference) {
            try {
                C0389s0 s0Var = (C0389s0) this.f8279c.f2148b;
                atomicReference.set(s0Var.f8735d.s(s0Var.q().s(), H.f8155c0));
                this.f8278b.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        AtomicReference atomicReference = this.f8278b;
        synchronized (atomicReference) {
            try {
                C0389s0 s0Var = (C0389s0) this.f8279c.f2148b;
                atomicReference.set(Long.valueOf(s0Var.f8735d.t(s0Var.q().s(), H.f8158d0)));
                this.f8278b.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        AtomicReference atomicReference = this.f8278b;
        synchronized (atomicReference) {
            try {
                C0389s0 s0Var = (C0389s0) this.f8279c.f2148b;
                atomicReference.set(Integer.valueOf(s0Var.f8735d.u(s0Var.q().s(), H.e0)));
                this.f8278b.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        AtomicReference atomicReference = this.f8278b;
        synchronized (atomicReference) {
            try {
                C0389s0 s0Var = (C0389s0) this.f8279c.f2148b;
                atomicReference.set(Double.valueOf(s0Var.f8735d.v(s0Var.q().s(), H.f8163f0)));
                this.f8278b.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void run() {
        switch (this.f8277a) {
            case 0:
                AtomicReference atomicReference = this.f8278b;
                synchronized (atomicReference) {
                    try {
                        C0389s0 s0Var = (C0389s0) this.f8279c.f2148b;
                        atomicReference.set(Boolean.valueOf(s0Var.f8735d.w(s0Var.q().s(), H.f8152b0)));
                        this.f8278b.notify();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                a();
                return;
            case 2:
                b();
                return;
            case 3:
                c();
                return;
            case 4:
                d();
                return;
            case 5:
                R0 r02 = this.f8279c;
                C0357h0 h0Var = ((C0389s0) r02.f2148b).f8736e;
                C0389s0.j(h0Var);
                Bundle y8 = h0Var.f8594o.y();
                C0376n1 o5 = ((C0389s0) r02.f2148b).o();
                o5.m();
                o5.n();
                C0376n1 n1Var = o5;
                o5.A(new N((Object) n1Var, (Object) this.f8278b, (Object) o5.C(false), (Object) y8, 10));
                return;
            default:
                C0376n1 o9 = ((C0389s0) this.f8279c.f2148b).o();
                D1 a3 = D1.a(X0.SGTM_CLIENT);
                o9.m();
                o9.n();
                C0376n1 n1Var2 = o9;
                o9.A(new N((Object) n1Var2, (Object) this.f8278b, (Object) o9.C(false), (Object) a3, 11));
                return;
        }
    }

    public M0(R0 r02, AtomicReference atomicReference, int i6) {
        this.f8277a = i6;
        switch (i6) {
            case 1:
                this.f8278b = atomicReference;
                Objects.requireNonNull(r02);
                this.f8279c = r02;
                return;
            case 2:
                this.f8278b = atomicReference;
                Objects.requireNonNull(r02);
                this.f8279c = r02;
                return;
            case 3:
                this.f8278b = atomicReference;
                Objects.requireNonNull(r02);
                this.f8279c = r02;
                return;
            case 4:
                this.f8278b = atomicReference;
                Objects.requireNonNull(r02);
                this.f8279c = r02;
                return;
            default:
                this.f8278b = atomicReference;
                Objects.requireNonNull(r02);
                this.f8279c = r02;
                return;
        }
    }
}
