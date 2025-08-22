package B8;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;

public final class m implements n {

    /* renamed from: a  reason: collision with root package name */
    public final l f450a;

    /* renamed from: b  reason: collision with root package name */
    public n f451b;

    public m(l lVar) {
        this.f450a = lVar;
    }

    public final String a(SSLSocket sSLSocket) {
        n e9 = e(sSLSocket);
        if (e9 != null) {
            return e9.a(sSLSocket);
        }
        return null;
    }

    public final boolean b(SSLSocket sSLSocket) {
        return this.f450a.b(sSLSocket);
    }

    public final boolean c() {
        return true;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        k.f(list, "protocols");
        n e9 = e(sSLSocket);
        if (e9 != null) {
            e9.d(sSLSocket, str, list);
        }
    }

    public final synchronized n e(SSLSocket sSLSocket) {
        try {
            if (this.f451b == null && this.f450a.b(sSLSocket)) {
                this.f451b = this.f450a.e(sSLSocket);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f451b;
    }
}
