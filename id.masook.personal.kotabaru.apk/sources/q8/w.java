package Q8;

public final class w implements v {

    /* renamed from: a  reason: collision with root package name */
    public final v f5001a;

    public w(v vVar) {
        this.f5001a = vVar;
    }

    public static w a(v vVar) {
        if (vVar instanceof r) {
            return ((r) vVar).f4943a;
        }
        if (vVar instanceof w) {
            return (w) vVar;
        }
        if (vVar == null) {
            return null;
        }
        return new w(vVar);
    }

    public final int d(q qVar, String str, int i6) {
        return this.f5001a.d(qVar, str, i6);
    }

    public final int e() {
        return this.f5001a.e();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            return this.f5001a.equals(((w) obj).f5001a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5001a.hashCode();
    }
}
