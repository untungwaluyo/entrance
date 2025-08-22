package m2;

/* renamed from: m2.b  reason: case insensitive filesystem */
public final class C1407b {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f20548a;

    public C1407b(Integer num) {
        this.f20548a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1407b)) {
            return false;
        }
        C1407b bVar = (C1407b) obj;
        Integer num = this.f20548a;
        if (num != null) {
            return num.equals(bVar.f20548a);
        }
        if (bVar.f20548a == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        Integer num = this.f20548a;
        if (num == null) {
            i6 = 0;
        } else {
            i6 = num.hashCode();
        }
        return i6 ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f20548a + "}";
    }
}
