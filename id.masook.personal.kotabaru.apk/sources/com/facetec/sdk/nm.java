package com.facetec.sdk;

import com.facetec.sdk.oc;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

public final class nm {

    /* renamed from: c  reason: collision with root package name */
    public static int f11993c;
    public static int j;

    /* renamed from: a  reason: collision with root package name */
    public final List<ns> f11994a;

    /* renamed from: b  reason: collision with root package name */
    public final Proxy f11995b;

    /* renamed from: d  reason: collision with root package name */
    public SocketFactory f11996d;

    /* renamed from: e  reason: collision with root package name */
    final SSLSocketFactory f11997e;

    /* renamed from: f  reason: collision with root package name */
    private oc f11998f;

    /* renamed from: g  reason: collision with root package name */
    private List<oh> f11999g;

    /* renamed from: h  reason: collision with root package name */
    private np f12000h;

    /* renamed from: i  reason: collision with root package name */
    private nx f12001i;

    /* renamed from: l  reason: collision with root package name */
    private nq f12002l;

    /* renamed from: m  reason: collision with root package name */
    private HostnameVerifier f12003m;

    /* renamed from: n  reason: collision with root package name */
    private ProxySelector f12004n;

    public nm(String str, int i6, nx nxVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, nq nqVar, np npVar, Proxy proxy, List<oh> list, List<ns> list2, ProxySelector proxySelector) {
        String str2;
        String str3 = str;
        int i9 = i6;
        nx nxVar2 = nxVar;
        SocketFactory socketFactory2 = socketFactory;
        SSLSocketFactory sSLSocketFactory2 = sSLSocketFactory;
        np npVar2 = npVar;
        ProxySelector proxySelector2 = proxySelector;
        oc.e eVar = new oc.e();
        if (sSLSocketFactory2 != null) {
            str2 = "https";
        } else {
            str2 = "http";
        }
        if (str2.equalsIgnoreCase("http")) {
            eVar.f12142e = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            eVar.f12142e = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        if (str3 != null) {
            String c9 = oc.e.c(str, 0, str.length());
            if (c9 != null) {
                eVar.f12140c = c9;
                if (i9 <= 0 || i9 > 65535) {
                    throw new IllegalArgumentException("unexpected port: ".concat(String.valueOf(i6)));
                }
                eVar.f12139b = i9;
                this.f11998f = eVar.a();
                if (nxVar2 != null) {
                    this.f12001i = nxVar2;
                    if (socketFactory2 != null) {
                        this.f11996d = socketFactory2;
                        if (npVar2 != null) {
                            this.f12000h = npVar2;
                            if (list != null) {
                                this.f11999g = or.e(list);
                                if (list2 != null) {
                                    this.f11994a = or.e(list2);
                                    if (proxySelector2 != null) {
                                        this.f12004n = proxySelector2;
                                        this.f11995b = proxy;
                                        this.f11997e = sSLSocketFactory2;
                                        this.f12003m = hostnameVerifier;
                                        this.f12002l = nqVar;
                                        return;
                                    }
                                    throw new NullPointerException("proxySelector == null");
                                }
                                throw new NullPointerException("connectionSpecs == null");
                            }
                            throw new NullPointerException("protocols == null");
                        }
                        throw new NullPointerException("proxyAuthenticator == null");
                    }
                    throw new NullPointerException("socketFactory == null");
                }
                throw new NullPointerException("dns == null");
            }
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        throw new NullPointerException("host == null");
    }

    public static int i() {
        int i6 = f11993c;
        int i9 = i6 % 7380443;
        f11993c = i6 + 1;
        if (i9 != 0) {
            return j;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        j = freeMemory;
        return freeMemory;
    }

    public final np a() {
        return this.f12000h;
    }

    public final ProxySelector b() {
        return this.f12004n;
    }

    public final nx c() {
        return this.f12001i;
    }

    public final oc d() {
        return this.f11998f;
    }

    public final List<oh> e() {
        return this.f11999g;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) obj;
        if (!this.f11998f.equals(nmVar.f11998f) || !a(nmVar)) {
            return false;
        }
        return true;
    }

    public final HostnameVerifier f() {
        return this.f12003m;
    }

    public final SSLSocketFactory h() {
        return this.f11997e;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int hashCode = this.f12001i.hashCode();
        int hashCode2 = this.f12000h.hashCode();
        int hashCode3 = this.f11999g.hashCode();
        int hashCode4 = this.f11994a.hashCode();
        int hashCode5 = (this.f12004n.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f11998f.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Proxy proxy = this.f11995b;
        int i11 = 0;
        if (proxy != null) {
            i6 = proxy.hashCode();
        } else {
            i6 = 0;
        }
        int i12 = (hashCode5 + i6) * 31;
        SSLSocketFactory sSLSocketFactory = this.f11997e;
        if (sSLSocketFactory != null) {
            i9 = sSLSocketFactory.hashCode();
        } else {
            i9 = 0;
        }
        int i13 = (i12 + i9) * 31;
        HostnameVerifier hostnameVerifier = this.f12003m;
        if (hostnameVerifier != null) {
            i10 = hostnameVerifier.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = (i13 + i10) * 31;
        nq nqVar = this.f12002l;
        if (nqVar != null) {
            i11 = nqVar.hashCode();
        }
        return i14 + i11;
    }

    public final nq j() {
        return this.f12002l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.f11998f.i());
        sb.append(":");
        sb.append(this.f11998f.h());
        if (this.f11995b != null) {
            sb.append(", proxy=");
            sb.append(this.f11995b);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f12004n);
        }
        sb.append("}");
        return sb.toString();
    }

    public final boolean a(nm nmVar) {
        return this.f12001i.equals(nmVar.f12001i) && this.f12000h.equals(nmVar.f12000h) && this.f11999g.equals(nmVar.f11999g) && this.f11994a.equals(nmVar.f11994a) && this.f12004n.equals(nmVar.f12004n) && or.e((Object) this.f11995b, (Object) nmVar.f11995b) && or.e((Object) this.f11997e, (Object) nmVar.f11997e) && or.e((Object) this.f12003m, (Object) nmVar.f12003m) && or.e((Object) this.f12002l, (Object) nmVar.f12002l) && d().h() == nmVar.d().h();
    }
}
