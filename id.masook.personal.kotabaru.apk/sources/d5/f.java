package d5;

import e5.C0873a;
import kotlin.jvm.internal.k;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final C0873a f15711a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15712b;

    /* renamed from: c  reason: collision with root package name */
    public final e f15713c;

    public f(C0873a aVar, int i6, e eVar) {
        k.f(aVar, "size");
        this.f15711a = aVar;
        this.f15712b = i6;
        this.f15713c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (k.a(this.f15711a, fVar.f15711a) && this.f15712b == fVar.f15712b && k.a(this.f15713c, fVar.f15713c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15713c.hashCode() + (((this.f15711a.hashCode() * 31) + this.f15712b) * 31);
    }

    public final String toString() {
        return "DayConfig(size=" + this.f15711a + ", dayViewRes=" + this.f15712b + ", viewBinder=" + this.f15713c + ')';
    }
}
