package b4;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final p f8867a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f8868b;

    public g(p pVar, boolean z9) {
        this.f8867a = pVar;
        this.f8868b = z9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!gVar.f8867a.equals(this.f8867a) || gVar.f8868b != this.f8868b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f8867a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f8868b).hashCode();
    }
}
