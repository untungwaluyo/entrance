package q8;

import E8.c;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.k;
import r8.C1683e;

/* renamed from: q8.a  reason: case insensitive filesystem */
public final class C1635a {

    /* renamed from: a  reason: collision with root package name */
    public final C1651q f22511a;

    /* renamed from: b  reason: collision with root package name */
    public final SocketFactory f22512b;

    /* renamed from: c  reason: collision with root package name */
    public final SSLSocketFactory f22513c;

    /* renamed from: d  reason: collision with root package name */
    public final c f22514d;

    /* renamed from: e  reason: collision with root package name */
    public final C1644j f22515e;

    /* renamed from: f  reason: collision with root package name */
    public final C1651q f22516f;

    /* renamed from: g  reason: collision with root package name */
    public final ProxySelector f22517g;

    /* renamed from: h  reason: collision with root package name */
    public final C1656v f22518h;

    /* renamed from: i  reason: collision with root package name */
    public final List f22519i;
    public final List j;

    public C1635a(String str, int i6, C1651q qVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, c cVar, C1644j jVar, C1651q qVar2, List list, List list2, ProxySelector proxySelector) {
        String str2;
        k.f(str, "uriHost");
        k.f(qVar, "dns");
        k.f(socketFactory, "socketFactory");
        k.f(qVar2, "proxyAuthenticator");
        k.f(list, "protocols");
        k.f(list2, "connectionSpecs");
        k.f(proxySelector, "proxySelector");
        this.f22511a = qVar;
        this.f22512b = socketFactory;
        this.f22513c = sSLSocketFactory;
        this.f22514d = cVar;
        this.f22515e = jVar;
        this.f22516f = qVar2;
        this.f22517g = proxySelector;
        C1655u uVar = new C1655u();
        if (sSLSocketFactory != null) {
            str2 = "https";
        } else {
            str2 = "http";
        }
        uVar.f(str2);
        uVar.c(str);
        uVar.e(i6);
        this.f22518h = uVar.a();
        this.f22519i = C1683e.k(list);
        this.j = C1683e.k(list2);
    }

    public final boolean a(C1635a aVar) {
        k.f(aVar, "that");
        if (!k.a(this.f22511a, aVar.f22511a) || !k.a(this.f22516f, aVar.f22516f) || !k.a(this.f22519i, aVar.f22519i) || !k.a(this.j, aVar.j) || !k.a(this.f22517g, aVar.f22517g) || !k.a((Object) null, (Object) null) || !k.a(this.f22513c, aVar.f22513c) || !k.a(this.f22514d, aVar.f22514d) || !k.a(this.f22515e, aVar.f22515e) || this.f22518h.f22627e != aVar.f22518h.f22627e) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1635a) {
            C1635a aVar = (C1635a) obj;
            if (!k.a(this.f22518h, aVar.f22518h) || !a(aVar)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int d9 = A1.c.d(this.f22518h.f22631i, 527, 31);
        int hashCode = this.f22516f.hashCode();
        int e9 = A1.c.e(this.j, A1.c.e(this.f22519i, (hashCode + ((this.f22511a.hashCode() + d9) * 31)) * 31, 31), 31);
        int hashCode2 = Objects.hashCode(this.f22513c);
        int hashCode3 = Objects.hashCode(this.f22514d);
        return Objects.hashCode(this.f22515e) + ((hashCode3 + ((hashCode2 + ((this.f22517g.hashCode() + e9) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        C1656v vVar = this.f22518h;
        sb.append(vVar.f22626d);
        sb.append(':');
        sb.append(vVar.f22627e);
        sb.append(", ");
        sb.append("proxySelector=" + this.f22517g);
        sb.append('}');
        return sb.toString();
    }
}
