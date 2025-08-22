package q8;

import A8.h;
import C8.a;
import E8.c;
import h0.C1015a;
import io.sentry.C1261v1;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.k;
import l1.C1393f;
import l4.C1398a;
import q4.C1613b;
import r8.C1683e;
import t8.C1745c;

/* renamed from: q8.C  reason: case insensitive filesystem */
public final class C1619C implements C1642h {

    /* renamed from: C  reason: collision with root package name */
    public static final List f22413C = C1683e.l(new C1620D[]{C1620D.HTTP_2, C1620D.HTTP_1_1});

    /* renamed from: D  reason: collision with root package name */
    public static final List f22414D = C1683e.l(new C1649o[]{C1649o.f22584g, C1649o.f22586i});

    /* renamed from: A  reason: collision with root package name */
    public final C1745c f22415A;

    /* renamed from: B  reason: collision with root package name */
    public final C1261v1 f22416B;

    /* renamed from: a  reason: collision with root package name */
    public final C1613b f22417a;

    /* renamed from: b  reason: collision with root package name */
    public final List f22418b;

    /* renamed from: c  reason: collision with root package name */
    public final List f22419c;

    /* renamed from: d  reason: collision with root package name */
    public final C1398a f22420d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22421e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22422f;

    /* renamed from: g  reason: collision with root package name */
    public final C1636b f22423g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f22424h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f22425i;
    public final C1651q j;

    /* renamed from: k  reason: collision with root package name */
    public final C1640f f22426k;

    /* renamed from: l  reason: collision with root package name */
    public final C1651q f22427l;

    /* renamed from: m  reason: collision with root package name */
    public final ProxySelector f22428m;

    /* renamed from: n  reason: collision with root package name */
    public final C1651q f22429n;

    /* renamed from: o  reason: collision with root package name */
    public final SocketFactory f22430o;

    /* renamed from: p  reason: collision with root package name */
    public final SSLSocketFactory f22431p;

    /* renamed from: q  reason: collision with root package name */
    public final X509TrustManager f22432q;

    /* renamed from: r  reason: collision with root package name */
    public final List f22433r;

    /* renamed from: s  reason: collision with root package name */
    public final List f22434s;

    /* renamed from: t  reason: collision with root package name */
    public final c f22435t;

    /* renamed from: u  reason: collision with root package name */
    public final C1644j f22436u;

    /* renamed from: v  reason: collision with root package name */
    public final C1393f f22437v;

    /* renamed from: w  reason: collision with root package name */
    public final int f22438w;
    public final int x;

    /* renamed from: y  reason: collision with root package name */
    public final int f22439y;

    /* renamed from: z  reason: collision with root package name */
    public final C1015a f22440z;

    public C1619C(C1618B b9) {
        this.f22417a = b9.f22390a;
        this.f22418b = C1683e.k(b9.f22392c);
        this.f22419c = C1683e.k(b9.f22393d);
        this.f22420d = b9.f22394e;
        boolean z9 = b9.f22395f;
        this.f22421e = z9;
        boolean z10 = b9.f22396g;
        this.f22422f = z10;
        this.f22423g = b9.f22397h;
        this.f22424h = b9.f22398i;
        this.f22425i = b9.j;
        this.j = b9.f22399k;
        this.f22426k = b9.f22400l;
        this.f22427l = b9.f22401m;
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.f22428m = proxySelector == null ? a.f593a : proxySelector;
        this.f22429n = b9.f22402n;
        this.f22430o = b9.f22403o;
        List list = b9.f22406r;
        this.f22433r = list;
        this.f22434s = b9.f22407s;
        this.f22435t = b9.f22408t;
        int i6 = b9.f22411w;
        this.f22438w = i6;
        int i9 = b9.x;
        this.x = i9;
        int i10 = b9.f22412y;
        this.f22439y = i10;
        C1015a aVar = new C1015a(13);
        this.f22440z = aVar;
        this.f22415A = C1745c.f23373l;
        C1261v1 v1Var = b9.f22391b;
        if (v1Var == null) {
            C1261v1 v1Var2 = new C1261v1(i9, i10, i6, i9, z9, z10, aVar);
            b9.f22391b = v1Var2;
            v1Var = v1Var2;
        }
        this.f22416B = v1Var;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C1649o) it.next()).f22587a) {
                    SSLSocketFactory sSLSocketFactory = b9.f22404p;
                    if (sSLSocketFactory != null) {
                        this.f22431p = sSLSocketFactory;
                        C1393f fVar = b9.f22410v;
                        k.c(fVar);
                        this.f22437v = fVar;
                        X509TrustManager x509TrustManager = b9.f22405q;
                        k.c(x509TrustManager);
                        this.f22432q = x509TrustManager;
                        C1644j jVar = b9.f22409u;
                        jVar.getClass();
                        this.f22436u = !k.a(jVar.f22554b, fVar) ? new C1644j(jVar.f22553a, fVar) : jVar;
                    } else {
                        h hVar = h.f160a;
                        h.f160a.getClass();
                        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        instance.init((KeyStore) null);
                        TrustManager[] trustManagers = instance.getTrustManagers();
                        k.c(trustManagers);
                        if (trustManagers.length == 1) {
                            TrustManager trustManager = trustManagers[0];
                            if (trustManager instanceof X509TrustManager) {
                                k.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                                X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                                this.f22432q = x509TrustManager2;
                                h hVar2 = h.f160a;
                                hVar2.getClass();
                                try {
                                    SSLContext l5 = hVar2.l();
                                    l5.init((KeyManager[]) null, new TrustManager[]{x509TrustManager2}, (SecureRandom) null);
                                    SSLSocketFactory socketFactory = l5.getSocketFactory();
                                    k.e(socketFactory, "getSocketFactory(...)");
                                    this.f22431p = socketFactory;
                                    C1393f c9 = h.f160a.c(x509TrustManager2);
                                    this.f22437v = c9;
                                    C1644j jVar2 = b9.f22409u;
                                    jVar2.getClass();
                                    this.f22436u = !k.a(jVar2.f22554b, c9) ? new C1644j(jVar2.f22553a, c9) : jVar2;
                                } catch (GeneralSecurityException e9) {
                                    throw new AssertionError("No System TLS: " + e9, e9);
                                }
                            }
                        }
                        String arrays = Arrays.toString(trustManagers);
                        k.e(arrays, "toString(...)");
                        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
                    }
                }
            }
        }
        this.f22431p = null;
        this.f22437v = null;
        this.f22432q = null;
        this.f22436u = C1644j.f22552c;
        List list2 = this.f22418b;
        k.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (!list2.contains((Object) null)) {
            List list3 = this.f22419c;
            k.d(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
            if (!list3.contains((Object) null)) {
                List<C1649o> list4 = this.f22433r;
                boolean z11 = list4 instanceof Collection;
                X509TrustManager x509TrustManager3 = this.f22432q;
                C1393f fVar2 = this.f22437v;
                SSLSocketFactory sSLSocketFactory2 = this.f22431p;
                if (!z11 || !list4.isEmpty()) {
                    for (C1649o oVar : list4) {
                        if (oVar.f22587a) {
                            if (sSLSocketFactory2 == null) {
                                throw new IllegalStateException("sslSocketFactory == null");
                            } else if (fVar2 == null) {
                                throw new IllegalStateException("certificateChainCleaner == null");
                            } else if (x509TrustManager3 == null) {
                                throw new IllegalStateException("x509TrustManager == null");
                            } else {
                                return;
                            }
                        }
                    }
                }
                if (sSLSocketFactory2 != null) {
                    throw new IllegalStateException("Check failed.");
                } else if (fVar2 != null) {
                    throw new IllegalStateException("Check failed.");
                } else if (x509TrustManager3 != null) {
                    throw new IllegalStateException("Check failed.");
                } else if (!k.a(this.f22436u, C1644j.f22552c)) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                throw new IllegalStateException(("Null network interceptor: " + list3).toString());
            }
        } else {
            throw new IllegalStateException(("Null interceptor: " + list2).toString());
        }
    }

    public C1619C() {
        this(new C1618B());
    }
}
