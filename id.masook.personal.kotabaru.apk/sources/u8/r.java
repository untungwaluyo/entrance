package u8;

import A8.h;
import D8.a;
import I7.j;
import I7.m;
import J7.c;
import V3.b;
import Y1.e;
import com.google.android.gms.internal.measurement.J1;
import h0.C1015a;
import j4.n;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.k;
import q8.C1620D;
import q8.C1621E;
import q8.C1625I;
import q8.C1632P;
import q8.C1633Q;
import q8.C1635a;
import q8.C1649o;
import q8.C1656v;
import r8.C1680b;
import r8.C1681c;
import r8.C1683e;
import t8.C1745c;

public final class r implements v {

    /* renamed from: a  reason: collision with root package name */
    public final C1745c f23585a;

    /* renamed from: b  reason: collision with root package name */
    public final q f23586b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23587c;

    /* renamed from: d  reason: collision with root package name */
    public final int f23588d;

    /* renamed from: e  reason: collision with root package name */
    public final int f23589e;

    /* renamed from: f  reason: collision with root package name */
    public final int f23590f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f23591g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f23592h;

    /* renamed from: i  reason: collision with root package name */
    public final C1635a f23593i;
    public final C1015a j;

    /* renamed from: k  reason: collision with root package name */
    public final C1780a f23594k;

    /* renamed from: l  reason: collision with root package name */
    public n f23595l;

    /* renamed from: m  reason: collision with root package name */
    public w f23596m;

    /* renamed from: n  reason: collision with root package name */
    public C1633Q f23597n;

    /* renamed from: o  reason: collision with root package name */
    public final j f23598o = new j();

    public r(C1745c cVar, q qVar, int i6, int i9, int i10, int i11, boolean z9, boolean z10, C1635a aVar, C1015a aVar2, C1780a aVar3) {
        k.f(cVar, "taskRunner");
        k.f(qVar, "connectionPool");
        k.f(aVar, "address");
        k.f(aVar2, "routeDatabase");
        k.f(aVar3, "connectionUser");
        this.f23585a = cVar;
        this.f23586b = qVar;
        this.f23587c = i6;
        this.f23588d = i9;
        this.f23589e = i10;
        this.f23590f = i11;
        this.f23591g = z9;
        this.f23592h = z10;
        this.f23593i = aVar;
        this.j = aVar2;
        this.f23594k = aVar3;
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [java.util.List, java.lang.Object] */
    public final e a() {
        boolean z9;
        String str;
        int i6;
        boolean contains;
        List<InetAddress> list;
        C1633Q q5 = this.f23597n;
        if (q5 != null) {
            this.f23597n = null;
            return b(q5, (ArrayList) null);
        }
        n nVar = this.f23595l;
        if (nVar == null || nVar.f19703b >= nVar.f19702a.size()) {
            w wVar = this.f23596m;
            if (wVar == null) {
                wVar = new w(this.f23593i, this.j, this.f23594k, this.f23592h);
                this.f23596m = wVar;
            }
            if (!wVar.a()) {
                throw new IOException("exhausted all routes");
            } else if (wVar.a()) {
                ArrayList arrayList = new ArrayList();
                while (wVar.f23608f < wVar.f23607e.size()) {
                    if (wVar.f23608f < wVar.f23607e.size()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    C1635a aVar = wVar.f23603a;
                    if (z9) {
                        List list2 = wVar.f23607e;
                        int i9 = wVar.f23608f;
                        wVar.f23608f = i9 + 1;
                        Proxy proxy = (Proxy) list2.get(i9);
                        ArrayList arrayList2 = new ArrayList();
                        wVar.f23609g = arrayList2;
                        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                            C1656v vVar = aVar.f22518h;
                            str = vVar.f22626d;
                            i6 = vVar.f22627e;
                        } else {
                            SocketAddress address = proxy.address();
                            if (address instanceof InetSocketAddress) {
                                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                                k.f(inetSocketAddress, "<this>");
                                InetAddress address2 = inetSocketAddress.getAddress();
                                if (address2 == null) {
                                    str = inetSocketAddress.getHostName();
                                    k.e(str, "getHostName(...)");
                                } else {
                                    str = address2.getHostAddress();
                                    k.e(str, "getHostAddress(...)");
                                }
                                i6 = inetSocketAddress.getPort();
                            } else {
                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + address.getClass()).toString());
                            }
                        }
                        if (1 <= i6 && i6 < 65536) {
                            if (proxy.type() == Proxy.Type.SOCKS) {
                                arrayList2.add(InetSocketAddress.createUnresolved(str, i6));
                            } else {
                                d8.k kVar = C1680b.f22882a;
                                k.f(str, "<this>");
                                d8.k kVar2 = C1680b.f22882a;
                                kVar2.getClass();
                                if (kVar2.f15803a.matcher(str).matches()) {
                                    list = b.F(InetAddress.getByName(str));
                                } else {
                                    C1780a aVar2 = wVar.f23605c;
                                    aVar2.f23497a.getClass();
                                    aVar.f22511a.getClass();
                                    try {
                                        InetAddress[] allByName = InetAddress.getAllByName(str);
                                        k.e(allByName, "getAllByName(...)");
                                        List k02 = m.k0(allByName);
                                        if (!k02.isEmpty()) {
                                            aVar2.f23497a.getClass();
                                            list = k02;
                                        } else {
                                            throw new UnknownHostException(aVar.f22511a + " returned no addresses for " + str);
                                        }
                                    } catch (NullPointerException e9) {
                                        UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                                        unknownHostException.initCause(e9);
                                        throw unknownHostException;
                                    }
                                }
                                if (wVar.f23606d && list.size() >= 2) {
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object next : list) {
                                        if (((InetAddress) next) instanceof Inet6Address) {
                                            arrayList3.add(next);
                                        } else {
                                            arrayList4.add(next);
                                        }
                                    }
                                    if (!arrayList3.isEmpty() && !arrayList4.isEmpty()) {
                                        byte[] bArr = C1681c.f22883a;
                                        Iterator it = arrayList3.iterator();
                                        Iterator it2 = arrayList4.iterator();
                                        c g5 = b.g();
                                        while (true) {
                                            if (!it.hasNext() && !it2.hasNext()) {
                                                break;
                                            }
                                            if (it.hasNext()) {
                                                g5.add(it.next());
                                            }
                                            if (it2.hasNext()) {
                                                g5.add(it2.next());
                                            }
                                        }
                                        list = b.c(g5);
                                    }
                                }
                                for (InetAddress inetSocketAddress2 : list) {
                                    arrayList2.add(new InetSocketAddress(inetSocketAddress2, i6));
                                }
                            }
                            for (InetSocketAddress q9 : wVar.f23609g) {
                                C1633Q q10 = new C1633Q(wVar.f23603a, proxy, q9);
                                C1015a aVar3 = wVar.f23604b;
                                synchronized (aVar3) {
                                    contains = ((LinkedHashSet) aVar3.f16829a).contains(q10);
                                }
                                if (contains) {
                                    wVar.f23610h.add(q10);
                                } else {
                                    arrayList.add(q10);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                break;
                            }
                        } else {
                            throw new SocketException("No route to " + str + ':' + i6 + "; port is out of range");
                        }
                    } else {
                        throw new SocketException("No route to " + aVar.f22518h.f22626d + "; exhausted proxy configurations: " + wVar.f23607e);
                    }
                }
                if (arrayList.isEmpty()) {
                    I7.n.R(wVar.f23610h, arrayList);
                    wVar.f23610h.clear();
                }
                n nVar2 = new n(arrayList);
                this.f23595l = nVar2;
                if (this.f23594k.k()) {
                    throw new IOException("Canceled");
                } else if (nVar2.f19703b < arrayList.size()) {
                    int i10 = nVar2.f19703b;
                    nVar2.f19703b = 1 + i10;
                    return b((C1633Q) arrayList.get(i10), arrayList);
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                throw new NoSuchElementException();
            }
        } else {
            int i11 = nVar.f19703b;
            ArrayList arrayList5 = nVar.f19702a;
            if (i11 < arrayList5.size()) {
                int i12 = nVar.f19703b;
                nVar.f19703b = 1 + i12;
                return b((C1633Q) arrayList5.get(i12), (ArrayList) null);
            }
            throw new NoSuchElementException();
        }
    }

    public final e b(C1633Q q5, ArrayList arrayList) {
        C1621E e9;
        C1633Q q9 = q5;
        k.f(q9, "route");
        C1635a aVar = q9.f22500a;
        SSLSocketFactory sSLSocketFactory = aVar.f22513c;
        C1620D d9 = C1620D.H2_PRIOR_KNOWLEDGE;
        if (sSLSocketFactory == null) {
            if (aVar.j.contains(C1649o.f22586i)) {
                String str = q9.f22500a.f22518h.f22626d;
                h hVar = h.f160a;
                if (!h.f160a.i(str)) {
                    throw new UnknownServiceException(A1.c.k("CLEARTEXT communication to ", str, " not permitted by network security policy"));
                }
            } else {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
        } else if (aVar.f22519i.contains(d9)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        if (q9.f22501b.type() == Proxy.Type.HTTP) {
            C1635a aVar2 = q9.f22500a;
            if (aVar2.f22513c != null || aVar2.f22519i.contains(d9)) {
                a aVar3 = new a(15);
                C1656v vVar = q9.f22500a.f22518h;
                k.f(vVar, "url");
                aVar3.f671c = vVar;
                aVar3.p("CONNECT", (C1625I) null);
                C1635a aVar4 = q9.f22500a;
                aVar3.l("Host", C1683e.j(aVar4.f22518h, true));
                aVar3.l("Proxy-Connection", "Keep-Alive");
                aVar3.l("User-Agent", "okhttp/5.0.0-alpha.17");
                C1621E e10 = new C1621E(aVar3);
                C1632P p5 = C1632P.EMPTY;
                e eVar = new e(2);
                J1.j("Proxy-Authenticate");
                J1.k("OkHttp-Preemptive", "Proxy-Authenticate");
                eVar.m("Proxy-Authenticate");
                J1.b(eVar, "Proxy-Authenticate", "OkHttp-Preemptive");
                eVar.e();
                k.f(p5, "body");
                aVar4.f22516f.getClass();
                e9 = e10;
                return new e(this.f23585a, this.f23586b, this.f23587c, this.f23588d, this.f23589e, this.f23590f, this.f23591g, this.f23594k, this, q5, arrayList, 0, e9, -1, false);
            }
        }
        e9 = null;
        return new e(this.f23585a, this.f23586b, this.f23587c, this.f23588d, this.f23589e, this.f23590f, this.f23591g, this.f23594k, this, q5, arrayList, 0, e9, -1, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004b, code lost:
        if (r9 == false) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u8.s c(u8.e r11, java.util.ArrayList r12) {
        /*
            r10 = this;
            u8.q r0 = r10.f23586b
            u8.a r1 = r10.f23594k
            boolean r1 = r1.j()
            q8.a r2 = r10.f23593i
            u8.a r3 = r10.f23594k
            r4 = 1
            r5 = 0
            if (r11 == 0) goto L_0x0018
            boolean r6 = r11.d()
            if (r6 == 0) goto L_0x0018
            r6 = 1
            goto L_0x0019
        L_0x0018:
            r6 = 0
        L_0x0019:
            r0.getClass()
            java.lang.String r7 = "address"
            kotlin.jvm.internal.k.f(r2, r7)
            java.lang.String r7 = "connectionUser"
            kotlin.jvm.internal.k.f(r3, r7)
            java.util.concurrent.ConcurrentLinkedQueue r0 = r0.f23584f
            java.util.Iterator r0 = r0.iterator()
            java.lang.String r7 = "iterator(...)"
            kotlin.jvm.internal.k.e(r0, r7)
        L_0x0031:
            boolean r7 = r0.hasNext()
            r8 = 0
            if (r7 == 0) goto L_0x0078
            java.lang.Object r7 = r0.next()
            u8.p r7 = (u8.p) r7
            kotlin.jvm.internal.k.c(r7)
            monitor-enter(r7)
            if (r6 == 0) goto L_0x004f
            x8.q r9 = r7.f23570l     // Catch:{ all -> 0x0075 }
            if (r9 == 0) goto L_0x004a
            r9 = 1
            goto L_0x004b
        L_0x004a:
            r9 = 0
        L_0x004b:
            if (r9 != 0) goto L_0x004f
        L_0x004d:
            r9 = 0
            goto L_0x005a
        L_0x004f:
            boolean r9 = r7.h(r2, r12)     // Catch:{ all -> 0x0075 }
            if (r9 != 0) goto L_0x0056
            goto L_0x004d
        L_0x0056:
            r3.a(r7)     // Catch:{ all -> 0x0075 }
            r9 = 1
        L_0x005a:
            monitor-exit(r7)
            if (r9 == 0) goto L_0x0031
            boolean r9 = r7.i(r1)
            if (r9 == 0) goto L_0x0064
            goto L_0x0079
        L_0x0064:
            monitor-enter(r7)
            r7.f23571m = r4     // Catch:{ all -> 0x0072 }
            java.net.Socket r8 = r3.m()     // Catch:{ all -> 0x0072 }
            monitor-exit(r7)
            if (r8 == 0) goto L_0x0031
            r8.C1683e.c(r8)
            goto L_0x0031
        L_0x0072:
            r11 = move-exception
            monitor-exit(r7)
            throw r11
        L_0x0075:
            r11 = move-exception
            monitor-exit(r7)
            throw r11
        L_0x0078:
            r7 = r8
        L_0x0079:
            if (r7 != 0) goto L_0x007c
            return r8
        L_0x007c:
            if (r11 == 0) goto L_0x0089
            q8.Q r12 = r11.j
            r10.f23597n = r12
            java.net.Socket r11 = r11.f23521r
            if (r11 == 0) goto L_0x0089
            r8.C1683e.c(r11)
        L_0x0089:
            u8.a r11 = r10.f23594k
            r11.g(r7)
            u8.a r11 = r10.f23594k
            r11.h(r7)
            u8.s r11 = new u8.s
            r11.<init>(r7)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.r.c(u8.e, java.util.ArrayList):u8.s");
    }

    public final boolean d(C1656v vVar) {
        k.f(vVar, "url");
        C1656v vVar2 = this.f23593i.f22518h;
        if (vVar.f22627e != vVar2.f22627e || !k.a(vVar.f22626d, vVar2.f22626d)) {
            return false;
        }
        return true;
    }

    public final j f() {
        return this.f23598o;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0086 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0087  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u8.u g() {
        /*
            r5 = this;
            u8.a r0 = r5.f23594k
            u8.p r0 = r0.d()
            r1 = 0
            if (r0 != 0) goto L_0x000c
        L_0x0009:
            r2 = r1
            goto L_0x0084
        L_0x000c:
            u8.a r2 = r5.f23594k
            boolean r2 = r2.j()
            boolean r2 = r0.i(r2)
            monitor-enter(r0)
            if (r2 != 0) goto L_0x0029
            boolean r2 = r0.f23571m     // Catch:{ all -> 0x0026 }
            r3 = 1
            r2 = r2 ^ r3
            r0.f23571m = r3     // Catch:{ all -> 0x0026 }
            u8.a r3 = r5.f23594k     // Catch:{ all -> 0x0026 }
            java.net.Socket r3 = r3.m()     // Catch:{ all -> 0x0026 }
            goto L_0x0046
        L_0x0026:
            r1 = move-exception
            goto L_0x00ad
        L_0x0029:
            boolean r2 = r0.f23571m     // Catch:{ all -> 0x0026 }
            r3 = 0
            if (r2 != 0) goto L_0x003e
            q8.Q r2 = r0.f23563d     // Catch:{ all -> 0x0026 }
            q8.a r2 = r2.f22500a     // Catch:{ all -> 0x0026 }
            q8.v r2 = r2.f22518h     // Catch:{ all -> 0x0026 }
            boolean r2 = r5.d(r2)     // Catch:{ all -> 0x0026 }
            if (r2 != 0) goto L_0x003b
            goto L_0x003e
        L_0x003b:
            r3 = r1
        L_0x003c:
            r2 = 0
            goto L_0x0046
        L_0x003e:
            u8.a r2 = r5.f23594k     // Catch:{ all -> 0x0026 }
            java.net.Socket r2 = r2.m()     // Catch:{ all -> 0x0026 }
            r3 = r2
            goto L_0x003c
        L_0x0046:
            monitor-exit(r0)
            u8.a r4 = r5.f23594k
            u8.p r4 = r4.d()
            if (r4 == 0) goto L_0x005f
            if (r3 != 0) goto L_0x0057
            u8.s r2 = new u8.s
            r2.<init>(r0)
            goto L_0x0084
        L_0x0057:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            r0.<init>(r1)
            throw r0
        L_0x005f:
            if (r3 == 0) goto L_0x0064
            r8.C1683e.c(r3)
        L_0x0064:
            u8.a r0 = r5.f23594k
            u8.o r0 = r0.f23497a
            r0.getClass()
            u8.a r0 = r5.f23594k
            java.lang.String r4 = "call"
            u8.o r0 = r0.f23497a
            kotlin.jvm.internal.k.f(r0, r4)
            if (r3 == 0) goto L_0x007c
            u8.a r0 = r5.f23594k
            r0.getClass()
            goto L_0x0009
        L_0x007c:
            if (r2 == 0) goto L_0x0009
            u8.a r0 = r5.f23594k
            r0.getClass()
            goto L_0x0009
        L_0x0084:
            if (r2 == 0) goto L_0x0087
            return r2
        L_0x0087:
            u8.s r0 = r5.c(r1, r1)
            if (r0 == 0) goto L_0x008e
            return r0
        L_0x008e:
            I7.j r0 = r5.f23598o
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x009f
            I7.j r0 = r5.f23598o
            java.lang.Object r0 = r0.removeFirst()
            u8.u r0 = (u8.u) r0
            return r0
        L_0x009f:
            u8.e r0 = r5.a()
            java.util.ArrayList r1 = r0.f23514k
            u8.s r1 = r5.c(r0, r1)
            if (r1 == 0) goto L_0x00ac
            return r1
        L_0x00ac:
            return r0
        L_0x00ad:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u8.r.g():u8.u");
    }

    public final C1635a i() {
        return this.f23593i;
    }

    public final boolean j(p pVar) {
        w wVar;
        C1633Q q5;
        if (!this.f23598o.isEmpty() || this.f23597n != null) {
            return true;
        }
        if (pVar != null) {
            synchronized (pVar) {
                q5 = null;
                if (pVar.f23573o == 0) {
                    if (pVar.f23571m) {
                        if (C1683e.a(pVar.f23563d.f22500a.f22518h, this.f23593i.f22518h)) {
                            q5 = pVar.f23563d;
                        }
                    }
                }
            }
            if (q5 != null) {
                this.f23597n = q5;
                return true;
            }
        }
        n nVar = this.f23595l;
        if ((nVar == null || nVar.f19703b >= nVar.f19702a.size()) && (wVar = this.f23596m) != null) {
            return wVar.a();
        }
        return true;
    }

    public final boolean u() {
        return this.f23594k.k();
    }
}
