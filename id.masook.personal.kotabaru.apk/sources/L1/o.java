package l1;

import c1.I;
import kotlin.jvm.internal.k;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public String f20365a;

    /* renamed from: b  reason: collision with root package name */
    public I f20366b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (k.a(this.f20365a, oVar.f20365a) && this.f20366b == oVar.f20366b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20366b.hashCode() + (this.f20365a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f20365a + ", state=" + this.f20366b + ')';
    }
}
