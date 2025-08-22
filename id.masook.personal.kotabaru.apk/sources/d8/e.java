package d8;

import a8.C0273c;
import kotlin.jvm.internal.k;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final String f15791a;

    /* renamed from: b  reason: collision with root package name */
    public final C0273c f15792b;

    public e(String str, C0273c cVar) {
        this.f15791a = str;
        this.f15792b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (k.a(this.f15791a, eVar.f15791a) && k.a(this.f15792b, eVar.f15792b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15792b.hashCode() + (this.f15791a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f15791a + ", range=" + this.f15792b + ')';
    }
}
