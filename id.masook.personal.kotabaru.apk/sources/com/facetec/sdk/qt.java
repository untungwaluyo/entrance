package com.facetec.sdk;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public final class qt implements qu {

    /* renamed from: b  reason: collision with root package name */
    public static int f12909b;

    /* renamed from: d  reason: collision with root package name */
    public static int f12910d;

    /* renamed from: a  reason: collision with root package name */
    private final Map<X500Principal, Set<X509Certificate>> f12911a = new LinkedHashMap();

    public qt(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set set = this.f12911a.get(subjectX500Principal);
            if (set == null) {
                set = new LinkedHashSet(1);
                this.f12911a.put(subjectX500Principal, set);
            }
            set.add(x509Certificate);
        }
    }

    public final X509Certificate b(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.f12911a.get(x509Certificate.getIssuerX500Principal());
        if (set == null) {
            return null;
        }
        for (X509Certificate x509Certificate2 : set) {
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return x509Certificate2;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qt) || !((qt) obj).f12911a.equals(this.f12911a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f12911a.hashCode();
    }

    public static int b() {
        int i6 = f12910d;
        int i9 = i6 % 6975278;
        f12910d = i6 + 1;
        if (i9 != 0) {
            return f12909b;
        }
        int id2 = (int) Thread.currentThread().getId();
        f12909b = id2;
        return id2;
    }
}
