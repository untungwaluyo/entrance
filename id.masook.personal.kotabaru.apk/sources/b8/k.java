package B8;

import A8.h;
import d4.C0846b;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

public final class k implements n {

    /* renamed from: a  reason: collision with root package name */
    public static final i f448a = new i();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f449b;

    static {
        boolean z9 = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, j.class.getClassLoader());
            if (Conscrypt.isAvailable() && j.a()) {
                z9 = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f449b = z9;
    }

    public final String a(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    public final boolean c() {
        return f449b;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        kotlin.jvm.internal.k.f(list, "protocols");
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            h hVar = h.f160a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C0846b.h(list).toArray(new String[0]));
        }
    }
}
