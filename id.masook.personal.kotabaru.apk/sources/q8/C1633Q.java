package q8;

import d8.l;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.k;
import r8.C1680b;

/* renamed from: q8.Q  reason: case insensitive filesystem */
public final class C1633Q {

    /* renamed from: a  reason: collision with root package name */
    public final C1635a f22500a;

    /* renamed from: b  reason: collision with root package name */
    public final Proxy f22501b;

    /* renamed from: c  reason: collision with root package name */
    public final InetSocketAddress f22502c;

    public C1633Q(C1635a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        k.f(aVar, "address");
        k.f(inetSocketAddress, "socketAddress");
        this.f22500a = aVar;
        this.f22501b = proxy;
        this.f22502c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1633Q) {
            C1633Q q5 = (C1633Q) obj;
            if (!k.a(q5.f22500a, this.f22500a) || !k.a(q5.f22501b, this.f22501b) || !k.a(q5.f22502c, this.f22502c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f22501b.hashCode();
        return this.f22502c.hashCode() + ((hashCode + ((this.f22500a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        String str;
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        C1635a aVar = this.f22500a;
        String str2 = aVar.f22518h.f22626d;
        InetSocketAddress inetSocketAddress = this.f22502c;
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null || (hostAddress = address.getHostAddress()) == null) {
            str = null;
        } else {
            str = C1680b.b(hostAddress);
        }
        if (l.E(str2, ':')) {
            sb.append("[");
            sb.append(str2);
            sb.append("]");
        } else {
            sb.append(str2);
        }
        C1656v vVar = aVar.f22518h;
        if (vVar.f22627e != inetSocketAddress.getPort() || str2.equals(str)) {
            sb.append(":");
            sb.append(vVar.f22627e);
        }
        if (!str2.equals(str)) {
            if (this.f22501b.equals(Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (str == null) {
                sb.append("<unresolved>");
            } else if (l.E(str, ':')) {
                sb.append("[");
                sb.append(str);
                sb.append("]");
            } else {
                sb.append(str);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        return sb.toString();
    }
}
