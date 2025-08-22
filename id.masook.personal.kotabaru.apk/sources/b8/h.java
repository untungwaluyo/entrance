package B8;

import d4.C0846b;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

public final class h implements n {

    /* renamed from: a  reason: collision with root package name */
    public static final f f446a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f447b;

    /* JADX WARNING: type inference failed for: r0v0, types: [B8.f, java.lang.Object] */
    static {
        boolean z9 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, g.class.getClassLoader());
            z9 = true;
        } catch (ClassNotFoundException unused) {
        }
        f447b = z9;
    }

    public final String a(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || k.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    public final boolean c() {
        return f447b;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        k.f(list, "protocols");
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            A8.h hVar = A8.h.f160a;
            parameters.setApplicationProtocols((String[]) C0846b.h(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
