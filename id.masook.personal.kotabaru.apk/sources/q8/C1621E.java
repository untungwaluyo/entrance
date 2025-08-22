package q8;

import D8.a;
import H7.g;
import I7.t;
import I7.w;
import V3.b;
import Y1.e;
import java.util.Map;
import kotlin.jvm.internal.k;
import r8.C1681c;

/* renamed from: q8.E  reason: case insensitive filesystem */
public final class C1621E {

    /* renamed from: a  reason: collision with root package name */
    public final C1656v f22450a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22451b;

    /* renamed from: c  reason: collision with root package name */
    public final C1654t f22452c;

    /* renamed from: d  reason: collision with root package name */
    public final C1625I f22453d;

    /* renamed from: e  reason: collision with root package name */
    public final Map f22454e;

    /* renamed from: f  reason: collision with root package name */
    public C1641g f22455f;

    /* JADX WARNING: type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
    public C1621E(a aVar) {
        k.f(aVar, "builder");
        C1656v vVar = (C1656v) aVar.f671c;
        if (vVar != null) {
            this.f22450a = vVar;
            this.f22451b = (String) aVar.f670b;
            this.f22452c = ((e) aVar.f672d).e();
            this.f22453d = (C1625I) aVar.f673e;
            this.f22454e = w.M(aVar.f674f);
            return;
        }
        throw new IllegalStateException("url == null");
    }

    public final String a(String str) {
        k.f(str, "name");
        return this.f22452c.a(str);
    }

    public final a b() {
        a aVar = new a(15, false);
        Object obj = t.f2837a;
        aVar.f674f = obj;
        aVar.f671c = this.f22450a;
        aVar.f670b = this.f22451b;
        aVar.f673e = this.f22453d;
        Map map = this.f22454e;
        if (!map.isEmpty()) {
            obj = w.N(map);
        }
        aVar.f674f = obj;
        aVar.f672d = this.f22452c.c();
        return aVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append("Request{method=");
        sb.append(this.f22451b);
        sb.append(", url=");
        sb.append(this.f22450a);
        C1654t tVar = this.f22452c;
        if (tVar.size() != 0) {
            sb.append(", headers=[");
            int i6 = 0;
            for (Object next : tVar) {
                int i9 = i6 + 1;
                if (i6 >= 0) {
                    g gVar = (g) next;
                    String str = (String) gVar.f2047a;
                    String str2 = (String) gVar.f2048b;
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(str);
                    sb.append(':');
                    if (C1681c.l(str)) {
                        str2 = "██";
                    }
                    sb.append(str2);
                    i6 = i9;
                } else {
                    b.K();
                    throw null;
                }
            }
            sb.append(']');
        }
        Map map = this.f22454e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
