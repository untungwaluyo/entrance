package c1;

public final class u extends v {

    /* renamed from: a  reason: collision with root package name */
    public final C0443l f9052a = C0443l.f9036c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u.class != obj.getClass()) {
            return false;
        }
        return this.f9052a.equals(((u) obj).f9052a);
    }

    public final int hashCode() {
        return this.f9052a.hashCode() + (u.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.f9052a + '}';
    }
}
