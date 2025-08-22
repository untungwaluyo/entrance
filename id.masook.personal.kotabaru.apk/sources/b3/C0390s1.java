package b3;

import E2.e;
import V2.n;
import java.util.Objects;

/* renamed from: b3.s1  reason: case insensitive filesystem */
public final class C0390s1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final long f8756a;

    /* renamed from: b  reason: collision with root package name */
    public final long f8757b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n f8758c;

    public C0390s1(n nVar, long j, long j5) {
        Objects.requireNonNull(nVar);
        this.f8758c = nVar;
        this.f8756a = j;
        this.f8757b = j5;
    }

    public final void run() {
        C0381p0 p0Var = ((C0389s0) ((v1) this.f8758c.f5931c).f2148b).f8738g;
        C0389s0.l(p0Var);
        p0Var.v(new e((Object) this, 16));
    }
}
