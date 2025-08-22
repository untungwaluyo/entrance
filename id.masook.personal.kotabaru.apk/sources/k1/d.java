package K1;

public final class d implements h {

    /* renamed from: a  reason: collision with root package name */
    public final e f3382a;

    /* renamed from: b  reason: collision with root package name */
    public int f3383b;

    /* renamed from: c  reason: collision with root package name */
    public Class f3384c;

    public d(e eVar) {
        this.f3382a = eVar;
    }

    public final void a() {
        this.f3382a.l(this);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f3383b == dVar.f3383b && this.f3384c == dVar.f3384c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = this.f3383b * 31;
        Class cls = this.f3384c;
        if (cls != null) {
            i6 = cls.hashCode();
        } else {
            i6 = 0;
        }
        return i9 + i6;
    }

    public final String toString() {
        return "Key{size=" + this.f3383b + "array=" + this.f3384c + '}';
    }
}
