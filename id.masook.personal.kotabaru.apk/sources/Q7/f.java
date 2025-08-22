package q7;

import S0.b;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final b f22379a;

    /* renamed from: b  reason: collision with root package name */
    public final b f22380b;

    public f(b bVar, b bVar2) {
        this.f22379a = bVar;
        this.f22380b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!k.a(this.f22379a, fVar.f22379a) || !k.a(this.f22380b, fVar.f22380b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        b bVar = this.f22379a;
        if (bVar != null) {
            i6 = bVar.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = i6 * 31;
        b bVar2 = this.f22380b;
        if (bVar2 != null) {
            i9 = bVar2.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        return "OrientationState(deviceOrientation=" + this.f22379a + ", screenOrientation=" + this.f22380b + ")";
    }
}
