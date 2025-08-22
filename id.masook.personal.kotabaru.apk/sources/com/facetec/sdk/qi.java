package com.facetec.sdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

final class qi extends qp {

    /* renamed from: b  reason: collision with root package name */
    private Method f12851b;

    /* renamed from: c  reason: collision with root package name */
    private Method f12852c;

    private qi(Method method, Method method2) {
        this.f12851b = method;
        this.f12852c = method2;
    }

    public final String a(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f12852c.invoke(sSLSocket, new Object[0]);
            if (str == null || str.equals("")) {
                return null;
            }
            return str;
        } catch (InvocationTargetException e9) {
            if (e9.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw or.b("failed to get ALPN selected protocol", (Exception) e9);
        } catch (IllegalAccessException e10) {
            throw or.b("failed to get ALPN selected protocol", (Exception) e10);
        }
    }

    public final void b(SSLSocket sSLSocket, String str, List<oh> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> c9 = qp.c(list);
            this.f12851b.invoke(sSLParameters, new Object[]{c9.toArray(new String[c9.size()])});
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw or.b("unable to set ssl parameters", (Exception) e9);
        }
    }

    public static qi b() {
        try {
            return new qi(SSLParameters.class.getMethod("setApplicationProtocols", new Class[]{String[].class}), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
