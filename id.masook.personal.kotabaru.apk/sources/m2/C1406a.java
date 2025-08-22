package m2;

/* renamed from: m2.a  reason: case insensitive filesystem */
public final class C1406a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f20545a;

    /* renamed from: b  reason: collision with root package name */
    public final C1409d f20546b;

    /* renamed from: c  reason: collision with root package name */
    public final C1407b f20547c;

    public C1406a(Object obj, C1409d dVar, C1407b bVar) {
        this.f20545a = obj;
        this.f20546b = dVar;
        this.f20547c = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1406a)) {
            return false;
        }
        C1406a aVar = (C1406a) obj;
        aVar.getClass();
        if (this.f20545a.equals(aVar.f20545a) && this.f20546b.equals(aVar.f20546b)) {
            C1407b bVar = aVar.f20547c;
            C1407b bVar2 = this.f20547c;
            if (bVar2 == null) {
                if (bVar == null) {
                    return true;
                }
            } else if (bVar2.equals(bVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = ((((1000003 * 1000003) ^ this.f20545a.hashCode()) * 1000003) ^ this.f20546b.hashCode()) * 1000003;
        C1407b bVar = this.f20547c;
        if (bVar == null) {
            i6 = 0;
        } else {
            i6 = bVar.hashCode();
        }
        return (hashCode ^ i6) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f20545a + ", priority=" + this.f20546b + ", productData=" + this.f20547c + ", eventContext=null}";
    }
}
