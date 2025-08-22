package Q8;

public final class r implements v {

    /* renamed from: a  reason: collision with root package name */
    public final w f4943a;

    public r(w wVar) {
        this.f4943a = wVar;
    }

    public static v a(w wVar) {
        if (wVar instanceof w) {
            return wVar;
        }
        if (wVar == null) {
            return null;
        }
        return new r(wVar);
    }

    public final int d(q qVar, String str, int i6) {
        return this.f4943a.f5001a.d(qVar, str.toString(), i6);
    }

    public final int e() {
        return this.f4943a.f5001a.e();
    }
}
