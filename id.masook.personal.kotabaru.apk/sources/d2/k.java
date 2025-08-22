package d2;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public Class f15668a;

    /* renamed from: b  reason: collision with root package name */
    public Class f15669b;

    /* renamed from: c  reason: collision with root package name */
    public Class f15670c;

    public k(Class cls, Class cls2, Class cls3) {
        this.f15668a = cls;
        this.f15669b = cls2;
        this.f15670c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f15668a.equals(kVar.f15668a) && this.f15669b.equals(kVar.f15669b) && m.b(this.f15670c, kVar.f15670c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = (this.f15669b.hashCode() + (this.f15668a.hashCode() * 31)) * 31;
        Class cls = this.f15670c;
        if (cls != null) {
            i6 = cls.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f15668a + ", second=" + this.f15669b + '}';
    }
}
