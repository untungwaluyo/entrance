package f3;

import I2.D;
import W1.u;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: f3.p  reason: case insensitive filesystem */
public final class C0939p {

    /* renamed from: a  reason: collision with root package name */
    public final Object f16170a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final u f16171b = new u(3);

    /* renamed from: c  reason: collision with root package name */
    public boolean f16172c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f16173d;

    /* renamed from: e  reason: collision with root package name */
    public Object f16174e;

    /* renamed from: f  reason: collision with root package name */
    public Exception f16175f;

    public final void a(C0927d dVar) {
        this.f16171b.e(new C0937n((Executor) C0934k.f16152a, dVar));
        q();
    }

    public final void b(Executor executor, C0927d dVar) {
        this.f16171b.e(new C0937n(executor, dVar));
        q();
    }

    public final void c(Executor executor, C0928e eVar) {
        this.f16171b.e(new C0937n(executor, eVar));
        q();
    }

    public final void d(Executor executor, C0929f fVar) {
        this.f16171b.e(new C0937n(executor, fVar));
        q();
    }

    public final C0939p e(Executor executor, C0924a aVar) {
        C0939p pVar = new C0939p();
        this.f16171b.e(new C0936m(executor, aVar, pVar, 0));
        q();
        return pVar;
    }

    public final C0939p f(Executor executor, C0924a aVar) {
        C0939p pVar = new C0939p();
        this.f16171b.e(new C0936m(executor, aVar, pVar, 1));
        q();
        return pVar;
    }

    public final Exception g() {
        Exception exc;
        synchronized (this.f16170a) {
            exc = this.f16175f;
        }
        return exc;
    }

    public final Object h() {
        Object obj;
        synchronized (this.f16170a) {
            try {
                D.i("Task is not yet complete", this.f16172c);
                if (!this.f16173d) {
                    Exception exc = this.f16175f;
                    if (exc == null) {
                        obj = this.f16174e;
                    } else {
                        throw new RuntimeException(exc);
                    }
                } else {
                    throw new CancellationException("Task is already canceled.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public final boolean i() {
        boolean z9;
        synchronized (this.f16170a) {
            z9 = this.f16172c;
        }
        return z9;
    }

    public final boolean j() {
        boolean z9;
        synchronized (this.f16170a) {
            try {
                z9 = false;
                if (this.f16172c && !this.f16173d && this.f16175f == null) {
                    z9 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    public final C0939p k(Executor executor, C0932i iVar) {
        C0939p pVar = new C0939p();
        this.f16171b.e(new C0937n(executor, iVar, pVar));
        q();
        return pVar;
    }

    public final void l(Exception exc) {
        D.h(exc, "Exception must not be null");
        synchronized (this.f16170a) {
            p();
            this.f16172c = true;
            this.f16175f = exc;
        }
        this.f16171b.f(this);
    }

    public final void m(Object obj) {
        synchronized (this.f16170a) {
            p();
            this.f16172c = true;
            this.f16174e = obj;
        }
        this.f16171b.f(this);
    }

    public final void n() {
        synchronized (this.f16170a) {
            try {
                if (!this.f16172c) {
                    this.f16172c = true;
                    this.f16173d = true;
                    this.f16171b.f(this);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final boolean o(Object obj) {
        synchronized (this.f16170a) {
            try {
                if (this.f16172c) {
                    return false;
                }
                this.f16172c = true;
                this.f16174e = obj;
                this.f16171b.f(this);
                return true;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void p() {
        IllegalStateException illegalStateException;
        String str;
        if (this.f16172c) {
            int i6 = C0925b.f16150a;
            if (i()) {
                Exception g5 = g();
                if (g5 != null) {
                    str = "failure";
                } else if (j()) {
                    str = "result ".concat(String.valueOf(h()));
                } else if (this.f16173d) {
                    str = "cancellation";
                } else {
                    str = "unknown issue";
                }
                illegalStateException = new IllegalStateException("Complete with: ".concat(str), g5);
            } else {
                illegalStateException = new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            throw illegalStateException;
        }
    }

    public final void q() {
        synchronized (this.f16170a) {
            try {
                if (this.f16172c) {
                    this.f16171b.f(this);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }
}
