package q8;

import a8.C0271a;
import d8.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;
import l1.C1393f;

/* renamed from: q8.q  reason: case insensitive filesystem */
public final class C1651q implements C1636b {

    /* renamed from: a  reason: collision with root package name */
    public static final C1651q f22604a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final C1651q f22605b = new Object();

    public static final C1646l a(C1651q qVar, String str) {
        C1646l lVar = new C1646l(str);
        C1646l.f22557d.put(str, lVar);
        return lVar;
    }

    public static final void b(ArrayList arrayList, StringBuilder sb) {
        C0271a w7 = C1393f.w(C1393f.x(0, arrayList.size()), 2);
        int i6 = w7.f6748a;
        int i9 = w7.f6749b;
        int i10 = w7.f6750c;
        if ((i10 > 0 && i6 <= i9) || (i10 < 0 && i9 <= i6)) {
            while (true) {
                String str = (String) arrayList.get(i6);
                String str2 = (String) arrayList.get(i6 + 1);
                if (i6 > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (i6 != i9) {
                    i6 += i10;
                } else {
                    return;
                }
            }
        }
    }

    public static C1634S d(String str) {
        k.f(str, "javaName");
        int hashCode = str.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return C1634S.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return C1634S.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return C1634S.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return C1634S.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return C1634S.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(str));
    }

    public static C1620D e(String str) {
        C1620D d9 = C1620D.HTTP_1_0;
        if (!str.equals("http/1.0")) {
            d9 = C1620D.HTTP_1_1;
            if (!str.equals("http/1.1")) {
                d9 = C1620D.H2_PRIOR_KNOWLEDGE;
                if (!str.equals("h2_prior_knowledge")) {
                    d9 = C1620D.HTTP_2;
                    if (!str.equals("h2")) {
                        d9 = C1620D.SPDY_3;
                        if (!str.equals("spdy/3.1")) {
                            d9 = C1620D.QUIC;
                            if (!str.equals("quic")) {
                                d9 = C1620D.HTTP_3;
                                if (!s.A(str, "h3", false)) {
                                    throw new IOException("Unexpected protocol: ".concat(str));
                                }
                            }
                        }
                    }
                }
            }
        }
        return d9;
    }

    public synchronized C1646l c(String str) {
        C1646l lVar;
        String str2;
        try {
            k.f(str, "javaName");
            LinkedHashMap linkedHashMap = C1646l.f22557d;
            lVar = (C1646l) linkedHashMap.get(str);
            if (lVar == null) {
                if (s.A(str, "TLS_", false)) {
                    String substring = str.substring(4);
                    k.e(substring, "substring(...)");
                    str2 = "SSL_".concat(substring);
                } else if (s.A(str, "SSL_", false)) {
                    String substring2 = str.substring(4);
                    k.e(substring2, "substring(...)");
                    str2 = "TLS_".concat(substring2);
                } else {
                    str2 = str;
                }
                lVar = (C1646l) linkedHashMap.get(str2);
                if (lVar == null) {
                    lVar = new C1646l(str);
                }
                linkedHashMap.put(str, lVar);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return lVar;
    }

    public C1621E r(C1633Q q5, C1628L l5) {
        return null;
    }
}
