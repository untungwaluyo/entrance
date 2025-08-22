package b3;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: b3.n0  reason: case insensitive filesystem */
public final class C0375n0 extends FutureTask implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final long f8657a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f8658b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8659c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0381p0 f8660d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0375n0(C0381p0 p0Var, Runnable runnable, boolean z9, String str) {
        super(runnable, (Object) null);
        Objects.requireNonNull(p0Var);
        this.f8660d = p0Var;
        long andIncrement = C0381p0.f8691l.getAndIncrement();
        this.f8657a = andIncrement;
        this.f8659c = str;
        this.f8658b = z9;
        if (andIncrement == Long.MAX_VALUE) {
            Y y8 = ((C0389s0) p0Var.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Tasks index overflow");
        }
    }

    public final int compareTo(Object obj) {
        C0375n0 n0Var = (C0375n0) obj;
        boolean z9 = n0Var.f8658b;
        boolean z10 = this.f8658b;
        if (z10 == z9) {
            long j = n0Var.f8657a;
            long j5 = this.f8657a;
            int i6 = (j5 > j ? 1 : (j5 == j ? 0 : -1));
            if (i6 < 0) {
                return -1;
            }
            if (i6 <= 0) {
                Y y8 = ((C0389s0) this.f8660d.f2148b).f8737f;
                C0389s0.l(y8);
                y8.f8422h.b(Long.valueOf(j5), "Two tasks share the same index. index");
                return 0;
            }
        } else if (!z10) {
            return 1;
        } else {
            return -1;
        }
        return 1;
    }

    public final void setException(Throwable th) {
        Y y8 = ((C0389s0) this.f8660d.f2148b).f8737f;
        C0389s0.l(y8);
        y8.f8421g.b(th, this.f8659c);
        super.setException(th);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0375n0(C0381p0 p0Var, Callable callable, boolean z9) {
        super(callable);
        Objects.requireNonNull(p0Var);
        this.f8660d = p0Var;
        long andIncrement = C0381p0.f8691l.getAndIncrement();
        this.f8657a = andIncrement;
        this.f8659c = "Task exception on worker thread";
        this.f8658b = z9;
        if (andIncrement == Long.MAX_VALUE) {
            Y y8 = ((C0389s0) p0Var.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Tasks index overflow");
        }
    }
}
