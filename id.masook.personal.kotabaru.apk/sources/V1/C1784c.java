package v1;

import java.util.List;
import s1.e;
import s1.o;

/* renamed from: v1.c  reason: case insensitive filesystem */
public final class C1784c implements e {

    /* renamed from: a  reason: collision with root package name */
    public final C1783b f23615a;

    /* renamed from: b  reason: collision with root package name */
    public final C1783b f23616b;

    public C1784c(C1783b bVar, C1783b bVar2) {
        this.f23615a = bVar;
        this.f23616b = bVar2;
    }

    public final e f() {
        return new o(this.f23615a.f(), this.f23616b.f());
    }

    public final List h() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    public final boolean i() {
        if (!this.f23615a.i() || !this.f23616b.i()) {
            return false;
        }
        return true;
    }
}
