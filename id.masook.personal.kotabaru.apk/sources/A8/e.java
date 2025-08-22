package A8;

import E8.d;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;

public final class e implements d {

    /* renamed from: a  reason: collision with root package name */
    public final X509TrustManager f155a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f156b;

    public e(X509TrustManager x509TrustManager, Method method) {
        this.f155a = x509TrustManager;
        this.f156b = method;
    }

    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f156b.invoke(this.f155a, new Object[]{x509Certificate});
            k.d(invoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e9) {
            throw new AssertionError("unable to get issues and signature", e9);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (k.a(this.f155a, eVar.f155a) && k.a(this.f156b, eVar.f156b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f156b.hashCode() + (this.f155a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f155a + ", findByIssuerAndSignatureMethod=" + this.f156b + ')';
    }
}
