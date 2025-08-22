package u8;

import kotlin.jvm.internal.k;

public final class t {

    /* renamed from: a  reason: collision with root package name */
    public final u f23600a;

    /* renamed from: b  reason: collision with root package name */
    public final u f23601b;

    /* renamed from: c  reason: collision with root package name */
    public final Throwable f23602c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(u uVar, e eVar, Throwable th, int i6) {
        this(uVar, (i6 & 2) != 0 ? null : eVar, (i6 & 4) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (k.a(this.f23600a, tVar.f23600a) && k.a(this.f23601b, tVar.f23601b) && k.a(this.f23602c, tVar.f23602c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f23600a.hashCode() * 31;
        int i9 = 0;
        u uVar = this.f23601b;
        if (uVar == null) {
            i6 = 0;
        } else {
            i6 = uVar.hashCode();
        }
        int i10 = (hashCode + i6) * 31;
        Throwable th = this.f23602c;
        if (th != null) {
            i9 = th.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.f23600a + ", nextPlan=" + this.f23601b + ", throwable=" + this.f23602c + ')';
    }

    public t(u uVar, u uVar2, Throwable th) {
        this.f23600a = uVar;
        this.f23601b = uVar2;
        this.f23602c = th;
    }
}
