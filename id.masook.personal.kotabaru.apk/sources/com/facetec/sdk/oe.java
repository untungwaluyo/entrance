package com.facetec.sdk;

import android.os.Process;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

public final class oe {

    /* renamed from: b  reason: collision with root package name */
    public static int f12154b;

    /* renamed from: c  reason: collision with root package name */
    public static int f12155c;

    /* renamed from: a  reason: collision with root package name */
    private final List<Certificate> f12156a;

    /* renamed from: d  reason: collision with root package name */
    private final ot f12157d;

    /* renamed from: e  reason: collision with root package name */
    public final nt f12158e;

    /* renamed from: g  reason: collision with root package name */
    private final List<Certificate> f12159g;

    private oe(ot otVar, nt ntVar, List<Certificate> list, List<Certificate> list2) {
        this.f12157d = otVar;
        this.f12158e = ntVar;
        this.f12156a = list;
        this.f12159g = list2;
    }

    public static oe d(SSLSession sSLSession) {
        Certificate[] certificateArr;
        List list;
        List list2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        } else if (!"SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            nt d9 = nt.d(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            } else if (!"NONE".equals(protocol)) {
                ot d10 = ot.d(protocol);
                try {
                    certificateArr = sSLSession.getPeerCertificates();
                } catch (SSLPeerUnverifiedException unused) {
                    certificateArr = null;
                }
                if (certificateArr != null) {
                    list = or.e((T[]) certificateArr);
                } else {
                    list = Collections.emptyList();
                }
                Certificate[] localCertificates = sSLSession.getLocalCertificates();
                if (localCertificates != null) {
                    list2 = or.e((T[]) localCertificates);
                } else {
                    list2 = Collections.emptyList();
                }
                return new oe(d10, d9, list, list2);
            } else {
                throw new IOException("tlsVersion == NONE");
            }
        } else {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
    }

    public static int e() {
        int i6 = f12154b;
        int i9 = i6 % 9414455;
        f12154b = i6 + 1;
        if (i9 != 0) {
            return f12155c;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f12155c = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public final List<Certificate> c() {
        return this.f12156a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oe)) {
            return false;
        }
        oe oeVar = (oe) obj;
        if (!this.f12157d.equals(oeVar.f12157d) || !this.f12158e.equals(oeVar.f12158e) || !this.f12156a.equals(oeVar.f12156a) || !this.f12159g.equals(oeVar.f12159g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.f12158e.hashCode();
        int hashCode2 = this.f12156a.hashCode();
        return this.f12159g.hashCode() + ((hashCode2 + ((hashCode + ((this.f12157d.hashCode() + 527) * 31)) * 31)) * 31);
    }
}
