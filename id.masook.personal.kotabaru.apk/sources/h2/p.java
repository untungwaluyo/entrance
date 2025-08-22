package H2;

import F2.d;
import I2.C0083o;
import I2.D;
import java.util.Arrays;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final C0029b f1946a;

    /* renamed from: b  reason: collision with root package name */
    public final d f1947b;

    public /* synthetic */ p(C0029b bVar, d dVar) {
        this.f1946a = bVar;
        this.f1947b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof p)) {
            p pVar = (p) obj;
            if (!D.j(this.f1946a, pVar.f1946a) || !D.j(this.f1947b, pVar.f1947b)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1946a, this.f1947b});
    }

    public final String toString() {
        C0083o oVar = new C0083o(this);
        oVar.a(this.f1946a, "key");
        oVar.a(this.f1947b, "feature");
        return oVar.toString();
    }
}
