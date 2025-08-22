package f8;

public final class I implements U {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f16201a;

    public I(boolean z9) {
        this.f16201a = z9;
    }

    public final boolean b() {
        return this.f16201a;
    }

    public final g0 c() {
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.f16201a) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
