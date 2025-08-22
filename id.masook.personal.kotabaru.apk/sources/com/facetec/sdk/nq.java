package com.facetec.sdk;

import android.os.SystemClock;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class nq {

    /* renamed from: c  reason: collision with root package name */
    public static final nq f12027c = new c().a();

    /* renamed from: b  reason: collision with root package name */
    final Set<e> f12028b;

    /* renamed from: d  reason: collision with root package name */
    final qv f12029d;

    public static final class c {

        /* renamed from: c  reason: collision with root package name */
        public static int f12030c;

        /* renamed from: e  reason: collision with root package name */
        public static int f12031e;

        /* renamed from: b  reason: collision with root package name */
        public final List<e> f12032b = new ArrayList();

        public static int c() {
            int i6 = f12030c;
            int i9 = i6 % 7439583;
            f12030c = i6 + 1;
            if (i9 != 0) {
                return f12031e;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f12031e = elapsedRealtime;
            return elapsedRealtime;
        }

        public final nq a() {
            return new nq(new LinkedHashSet(this.f12032b), (qv) null);
        }
    }

    public static final class e {

        /* renamed from: e  reason: collision with root package name */
        public static int f12033e;

        /* renamed from: h  reason: collision with root package name */
        public static int f12034h;

        /* renamed from: a  reason: collision with root package name */
        final String f12035a;

        /* renamed from: b  reason: collision with root package name */
        final qz f12036b;

        /* renamed from: c  reason: collision with root package name */
        final String f12037c;

        /* renamed from: d  reason: collision with root package name */
        final String f12038d;

        public e(String str, String str2) {
            String str3;
            this.f12037c = str;
            if (str.startsWith("*.")) {
                StringBuilder sb = new StringBuilder("http://");
                sb.append(str.substring(2));
                str3 = oc.b(sb.toString()).i();
            } else {
                str3 = oc.b("http://".concat(str)).i();
            }
            this.f12038d = str3;
            if (str2.startsWith("sha1/")) {
                this.f12035a = "sha1/";
                this.f12036b = qz.d(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.f12035a = "sha256/";
                this.f12036b = qz.d(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(str2));
            }
            if (this.f12036b == null) {
                throw new IllegalArgumentException("pins must be base64: ".concat(str2));
            }
        }

        public static int b() {
            int i6 = f12033e;
            int i9 = i6 % 8641126;
            f12033e = i6 + 1;
            if (i9 != 0) {
                return f12034h;
            }
            int freeMemory = (int) Runtime.getRuntime().freeMemory();
            f12034h = freeMemory;
            return freeMemory;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (!this.f12037c.equals(eVar.f12037c) || !this.f12035a.equals(eVar.f12035a) || !this.f12036b.equals(eVar.f12036b)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int hashCode = this.f12035a.hashCode();
            return this.f12036b.hashCode() + ((hashCode + ((this.f12037c.hashCode() + 527) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f12035a);
            sb.append(this.f12036b.d());
            return sb.toString();
        }
    }

    public nq(Set<e> set, qv qvVar) {
        this.f12028b = set;
        this.f12029d = qvVar;
    }

    private static qz b(X509Certificate x509Certificate) {
        return qz.a(x509Certificate.getPublicKey().getEncoded()).e();
    }

    public static String c(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            StringBuilder sb = new StringBuilder("sha256/");
            sb.append(b((X509Certificate) certificate).d());
            return sb.toString();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nq)) {
            return false;
        }
        nq nqVar = (nq) obj;
        if (!or.e((Object) this.f12029d, (Object) nqVar.f12029d) || !this.f12028b.equals(nqVar.f12028b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        qv qvVar = this.f12029d;
        if (qvVar != null) {
            i6 = qvVar.hashCode();
        } else {
            i6 = 0;
        }
        return this.f12028b.hashCode() + (i6 * 31);
    }

    public final void b(String str, List<Certificate> list) {
        int i6;
        String str2 = str;
        List emptyList = Collections.emptyList();
        Iterator<e> it = this.f12028b.iterator();
        List list2 = emptyList;
        while (true) {
            i6 = 0;
            if (!it.hasNext()) {
                break;
            }
            e next = it.next();
            if (next.f12037c.startsWith("*.")) {
                int indexOf = str2.indexOf(46);
                if ((str.length() - indexOf) - 1 == next.f12038d.length()) {
                    String str3 = next.f12038d;
                    if (str.regionMatches(false, indexOf + 1, str3, 0, str3.length())) {
                        i6 = 1;
                    }
                }
            } else {
                i6 = str2.equals(next.f12038d);
            }
            if (i6 != 0) {
                if (list2.isEmpty()) {
                    list2 = new ArrayList();
                }
                list2.add(next);
            }
        }
        if (!list2.isEmpty()) {
            qv qvVar = this.f12029d;
            List<Certificate> list3 = list;
            List<Certificate> d9 = qvVar != null ? qvVar.d(list3, str2) : list3;
            int size = d9.size();
            for (int i9 = 0; i9 < size; i9++) {
                X509Certificate x509Certificate = (X509Certificate) d9.get(i9);
                int size2 = list2.size();
                qz qzVar = null;
                qz qzVar2 = null;
                for (int i10 = 0; i10 < size2; i10++) {
                    e eVar = (e) list2.get(i10);
                    if (eVar.f12035a.equals("sha256/")) {
                        if (qzVar == null) {
                            qzVar = b(x509Certificate);
                        }
                        if (eVar.f12036b.equals(qzVar)) {
                            return;
                        }
                    } else if (eVar.f12035a.equals("sha1/")) {
                        if (qzVar2 == null) {
                            qzVar2 = qz.a(x509Certificate.getPublicKey().getEncoded()).a();
                        }
                        if (eVar.f12036b.equals(qzVar2)) {
                            return;
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("unsupported hashAlgorithm: ");
                        sb.append(eVar.f12035a);
                        throw new AssertionError(sb.toString());
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
            int size3 = d9.size();
            for (int i11 = 0; i11 < size3; i11++) {
                X509Certificate x509Certificate2 = (X509Certificate) d9.get(i11);
                sb2.append("\n    ");
                sb2.append(c(x509Certificate2));
                sb2.append(": ");
                sb2.append(x509Certificate2.getSubjectDN().getName());
            }
            sb2.append("\n  Pinned certificates for ");
            sb2.append(str2);
            sb2.append(":");
            int size4 = list2.size();
            while (i6 < size4) {
                sb2.append("\n    ");
                sb2.append((e) list2.get(i6));
                i6++;
            }
            throw new SSLPeerUnverifiedException(sb2.toString());
        }
    }
}
