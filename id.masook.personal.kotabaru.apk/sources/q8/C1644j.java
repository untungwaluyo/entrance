package q8;

import I7.n;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.k;
import l1.C1393f;

/* renamed from: q8.j  reason: case insensitive filesystem */
public final class C1644j {

    /* renamed from: c  reason: collision with root package name */
    public static final C1644j f22552c = new C1644j(n.s0(new ArrayList()), (C1393f) null);

    /* renamed from: a  reason: collision with root package name */
    public final Set f22553a;

    /* renamed from: b  reason: collision with root package name */
    public final C1393f f22554b;

    public C1644j(Set set, C1393f fVar) {
        this.f22553a = set;
        this.f22554b = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1644j) {
            C1644j jVar = (C1644j) obj;
            if (!k.a(jVar.f22553a, this.f22553a) || !k.a(jVar.f22554b, this.f22554b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f22553a.hashCode() + 1517) * 41;
        C1393f fVar = this.f22554b;
        if (fVar != null) {
            i6 = fVar.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }
}
