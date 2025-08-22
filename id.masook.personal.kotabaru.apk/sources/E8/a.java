package E8;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final class a extends C1393f {

    /* renamed from: c  reason: collision with root package name */
    public final d f1036c;

    public a(d dVar) {
        k.f(dVar, "trustRootIndex");
        this.f1036c = dVar;
    }

    public static boolean B(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i6) {
        if (!k.a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) || x509Certificate2.getBasicConstraints() < i6) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final List e(String str, List list) {
        k.f(list, "chain");
        k.f(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        k.e(removeFirst, "removeFirst(...)");
        arrayList.add(removeFirst);
        boolean z9 = false;
        for (int i6 = 0; i6 < 9; i6++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            k.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate a3 = this.f1036c.a(x509Certificate);
            if (a3 != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(a3)) {
                    arrayList.add(a3);
                }
                if (B(a3, a3, arrayList.size() - 2)) {
                    return arrayList;
                }
                z9 = true;
            } else {
                Iterator it = arrayDeque.iterator();
                k.e(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    k.d(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (B(x509Certificate, x509Certificate2, arrayList.size() - 1)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z9) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a) || !k.a(((a) obj).f1036c, this.f1036c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1036c.hashCode();
    }
}
