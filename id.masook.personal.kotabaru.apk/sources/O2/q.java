package o2;

public final class q extends C {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f21237a;

    public q(Integer num) {
        this.f21237a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        Integer num = this.f21237a;
        q qVar = (q) ((C) obj);
        if (num != null) {
            return num.equals(qVar.f21237a);
        }
        if (qVar.f21237a == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        Integer num = this.f21237a;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        return i6 ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f21237a + "}";
    }
}
