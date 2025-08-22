package f3;

import java.util.concurrent.ExecutionException;

/* renamed from: f3.l  reason: case insensitive filesystem */
public final class C0935l implements C0929f, C0928e, C0926c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f16154a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final int f16155b;

    /* renamed from: c  reason: collision with root package name */
    public final C0939p f16156c;

    /* renamed from: d  reason: collision with root package name */
    public int f16157d;

    /* renamed from: e  reason: collision with root package name */
    public int f16158e;

    /* renamed from: f  reason: collision with root package name */
    public int f16159f;

    /* renamed from: g  reason: collision with root package name */
    public Exception f16160g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f16161h;

    public C0935l(int i6, C0939p pVar) {
        this.f16155b = i6;
        this.f16156c = pVar;
    }

    public final void a() {
        int i6 = this.f16157d + this.f16158e + this.f16159f;
        int i9 = this.f16155b;
        if (i6 == i9) {
            Exception exc = this.f16160g;
            C0939p pVar = this.f16156c;
            if (exc != null) {
                int i10 = this.f16158e;
                pVar.l(new ExecutionException(i10 + " out of " + i9 + " underlying tasks failed", this.f16160g));
            } else if (this.f16161h) {
                pVar.n();
            } else {
                pVar.m((Object) null);
            }
        }
    }

    public final void b() {
        synchronized (this.f16154a) {
            this.f16159f++;
            this.f16161h = true;
            a();
        }
    }

    public final void i(Object obj) {
        synchronized (this.f16154a) {
            this.f16157d++;
            a();
        }
    }

    public final void o(Exception exc) {
        synchronized (this.f16154a) {
            this.f16158e++;
            this.f16160g = exc;
            a();
        }
    }
}
