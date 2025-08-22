package com.facetec.sdk;

import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

final class ql extends qj {
    private ql(Class<?> cls) {
        super(cls, (qr<Socket>) null, (qr<Socket>) null, (qr<Socket>) null, (qr<Socket>) null);
    }

    public static qp c() {
        if (!qp.h()) {
            return null;
        }
        try {
            if (qj.e() >= 29) {
                return new ql(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    public final String a(SSLSocket sSLSocket) {
        String k2 = sSLSocket.getApplicationProtocol();
        if (k2 == null || k2.isEmpty()) {
            return null;
        }
        return k2;
    }

    public final void b(SSLSocket sSLSocket, String str, List<oh> list) {
        try {
            if (SSLSockets.isSupportedSocket(sSLSocket)) {
                SSLSockets.setUseSessionTickets(sSLSocket, true);
            }
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) qp.c(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e9) {
            throw new IOException("Android internal error", e9);
        }
    }
}
