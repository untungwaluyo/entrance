package N4;

import h4.j;
import kotlin.jvm.internal.k;
import n8.C1472d;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final C1472d f4272a;

    /* renamed from: b  reason: collision with root package name */
    public j f4273b = null;

    public a(C1472d dVar) {
        this.f4272a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f4272a.equals(aVar.f4272a) && k.a(this.f4273b, aVar.f4273b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f4272a.hashCode() * 31;
        j jVar = this.f4273b;
        if (jVar == null) {
            i6 = 0;
        } else {
            i6 = jVar.hashCode();
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "Dependency(mutex=" + this.f4272a + ", subscriber=" + this.f4273b + ')';
    }
}
