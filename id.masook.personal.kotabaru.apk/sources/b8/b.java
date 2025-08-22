package B8;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class b extends C1393f {

    /* renamed from: c  reason: collision with root package name */
    public final X509TrustManager f431c;

    /* renamed from: d  reason: collision with root package name */
    public final X509TrustManagerExtensions f432d;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f431c = x509TrustManager;
        this.f432d = x509TrustManagerExtensions;
    }

    public final List e(String str, List list) {
        k.f(list, "chain");
        k.f(str, "hostname");
        try {
            List<X509Certificate> checkServerTrusted = this.f432d.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            k.e(checkServerTrusted, "checkServerTrusted(...)");
            return checkServerTrusted;
        } catch (CertificateException e9) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e9.getMessage());
            sSLPeerUnverifiedException.initCause(e9);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b) || ((b) obj).f431c != this.f431c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f431c);
    }
}
