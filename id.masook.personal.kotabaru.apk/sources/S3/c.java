package S3;

public final class c extends b {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5277a;

    public c(Object obj) {
        this.f5277a = obj;
    }

    public final Object a() {
        return this.f5277a;
    }

    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f5277a.equals(((c) obj).f5277a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5277a.hashCode() + 1502476572;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f5277a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 13);
        sb.append("Optional.of(");
        sb.append(valueOf);
        sb.append(")");
        return sb.toString();
    }
}
