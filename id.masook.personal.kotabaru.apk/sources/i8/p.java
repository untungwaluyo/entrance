package I8;

import kotlin.jvm.internal.k;

public abstract class p implements F {

    /* renamed from: a  reason: collision with root package name */
    public final F f2905a;

    public p(F f9) {
        k.f(f9, "delegate");
        this.f2905a = f9;
    }

    public final I G() {
        return this.f2905a.G();
    }

    public void U(C0109i iVar, long j) {
        k.f(iVar, "source");
        this.f2905a.U(iVar, j);
    }

    public void close() {
        this.f2905a.close();
    }

    public void flush() {
        this.f2905a.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f2905a + ')';
    }
}
