package B8;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

public final class i implements l {
    public final boolean b(SSLSocket sSLSocket) {
        i iVar = k.f448a;
        if (!j.b() || !Conscrypt.isConscrypt(sSLSocket)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [B8.n, java.lang.Object] */
    public final n e(SSLSocket sSLSocket) {
        return new Object();
    }
}
