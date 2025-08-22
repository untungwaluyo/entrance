package c1;

public final class s extends v {

    /* renamed from: a  reason: collision with root package name */
    public final C0443l f9051a = C0443l.f9036c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        return this.f9051a.equals(((s) obj).f9051a);
    }

    public final int hashCode() {
        return this.f9051a.hashCode() + (s.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.f9051a + '}';
    }
}
