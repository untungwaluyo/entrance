package B8;

import A8.h;
import android.net.ssl.SSLSockets;
import android.os.Build;
import d4.C0846b;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.k;

public final class a implements n {
    public final String a(SSLSocket sSLSocket) {
        try {
            String k2 = sSLSocket.getApplicationProtocol();
            if (k2 == null || k2.equals("")) {
                return null;
            }
            return k2;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean b(SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    public final boolean c() {
        h hVar = h.f160a;
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public final void d(SSLSocket sSLSocket, String str, List list) {
        k.f(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            h hVar = h.f160a;
            sSLParameters.setApplicationProtocols((String[]) C0846b.h(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e9) {
            throw new IOException("Android internal error", e9);
        }
    }
}
