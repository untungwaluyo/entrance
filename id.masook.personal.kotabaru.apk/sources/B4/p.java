package b4;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final Class f8884a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f8885b;

    public p(Class cls, Class cls2) {
        this.f8884a = cls;
        this.f8885b = cls2;
    }

    public static p a(Class cls) {
        return new p(o.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (!this.f8885b.equals(pVar.f8885b)) {
            return false;
        }
        return this.f8884a.equals(pVar.f8884a);
    }

    public final int hashCode() {
        return this.f8884a.hashCode() + (this.f8885b.hashCode() * 31);
    }

    public final String toString() {
        Class<o> cls = o.class;
        Class cls2 = this.f8885b;
        Class<o> cls3 = this.f8884a;
        if (cls3 == cls) {
            return cls2.getName();
        }
        return "@" + cls3.getName() + " " + cls2.getName();
    }
}
