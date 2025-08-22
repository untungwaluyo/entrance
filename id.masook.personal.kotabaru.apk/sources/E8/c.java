package E8;

import I7.s;
import android.support.v4.media.session.h;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.k;

public final class c implements HostnameVerifier {

    /* renamed from: a  reason: collision with root package name */
    public static final c f1038a = new Object();

    public static List a(X509Certificate x509Certificate, int i6) {
        s sVar = s.f2836a;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return sVar;
            }
            ArrayList arrayList = new ArrayList();
            for (List next : subjectAlternativeNames) {
                if (next != null) {
                    if (next.size() >= 2) {
                        if (k.a(next.get(0), Integer.valueOf(i6))) {
                            Object obj = next.get(1);
                            if (obj != null) {
                                arrayList.add((String) obj);
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return sVar;
        }
    }

    public static boolean b(String str) {
        int i6;
        char c9;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            throw new IllegalArgumentException(A1.c.g(length2, "endIndex < beginIndex: ", " < 0").toString());
        } else if (length2 <= str.length()) {
            long j = 0;
            int i9 = 0;
            while (i9 < length2) {
                char charAt = str.charAt(i9);
                if (charAt < 128) {
                    j++;
                } else {
                    if (charAt < 2048) {
                        i6 = 2;
                    } else if (charAt < 55296 || charAt > 57343) {
                        i6 = 3;
                    } else {
                        int i10 = i9 + 1;
                        if (i10 < length2) {
                            c9 = str.charAt(i10);
                        } else {
                            c9 = 0;
                        }
                        if (charAt > 56319 || c9 < 56320 || c9 > 57343) {
                            j++;
                            i9 = i10;
                        } else {
                            j += (long) 4;
                            i9 += 2;
                        }
                    }
                    j += (long) i6;
                }
                i9++;
            }
            if (length == ((int) j)) {
                return true;
            }
            return false;
        } else {
            StringBuilder r7 = h.r(length2, "endIndex > string.length: ", " > ");
            r7.append(str.length());
            throw new IllegalArgumentException(r7.toString().toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:63:0x012d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(java.lang.String r11, java.security.cert.X509Certificate r12) {
        /*
            r0 = 1
            java.lang.String r1 = "host"
            kotlin.jvm.internal.k.f(r11, r1)
            d8.k r1 = r8.C1680b.f22882a
            d8.k r1 = r8.C1680b.f22882a
            r1.getClass()
            java.util.regex.Pattern r1 = r1.f15803a
            java.util.regex.Matcher r1 = r1.matcher(r11)
            boolean r1 = r1.matches()
            r2 = 0
            if (r1 == 0) goto L_0x0048
            java.lang.String r11 = r8.C1680b.b(r11)
            r1 = 7
            java.util.List r12 = a(r12, r1)
            boolean r1 = r12.isEmpty()
            if (r1 == 0) goto L_0x002c
        L_0x0029:
            r0 = 0
            goto L_0x012d
        L_0x002c:
            java.util.Iterator r12 = r12.iterator()
        L_0x0030:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0029
            java.lang.Object r1 = r12.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r8.C1680b.b(r1)
            boolean r1 = kotlin.jvm.internal.k.a(r11, r1)
            if (r1 == 0) goto L_0x0030
            goto L_0x012d
        L_0x0048:
            boolean r1 = b(r11)
            java.lang.String r3 = "toLowerCase(...)"
            java.lang.String r4 = "US"
            if (r1 == 0) goto L_0x005e
            java.util.Locale r1 = java.util.Locale.US
            kotlin.jvm.internal.k.e(r1, r4)
            java.lang.String r11 = r11.toLowerCase(r1)
            kotlin.jvm.internal.k.e(r11, r3)
        L_0x005e:
            r1 = 2
            java.util.List r12 = a(r12, r1)
            boolean r1 = r12.isEmpty()
            if (r1 == 0) goto L_0x006a
            goto L_0x0029
        L_0x006a:
            java.util.Iterator r12 = r12.iterator()
        L_0x006e:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x0029
            java.lang.Object r1 = r12.next()
            java.lang.String r1 = (java.lang.String) r1
            int r5 = r11.length()
            if (r5 != 0) goto L_0x0082
            goto L_0x00fc
        L_0x0082:
            java.lang.String r5 = "."
            boolean r6 = d8.s.A(r11, r5, r2)
            if (r6 != 0) goto L_0x00fc
            java.lang.String r6 = ".."
            boolean r7 = d8.s.v(r11, r6, r2)
            if (r7 == 0) goto L_0x0094
            goto L_0x00fc
        L_0x0094:
            if (r1 == 0) goto L_0x00fc
            int r7 = r1.length()
            if (r7 != 0) goto L_0x009d
            goto L_0x00fc
        L_0x009d:
            boolean r7 = d8.s.A(r1, r5, r2)
            if (r7 != 0) goto L_0x00fc
            boolean r6 = d8.s.v(r1, r6, r2)
            if (r6 == 0) goto L_0x00aa
            goto L_0x00fc
        L_0x00aa:
            boolean r6 = d8.s.v(r11, r5, r2)
            if (r6 != 0) goto L_0x00b5
            java.lang.String r6 = r11.concat(r5)
            goto L_0x00b6
        L_0x00b5:
            r6 = r11
        L_0x00b6:
            boolean r7 = d8.s.v(r1, r5, r2)
            if (r7 != 0) goto L_0x00c0
            java.lang.String r1 = r1.concat(r5)
        L_0x00c0:
            boolean r5 = b(r1)
            if (r5 == 0) goto L_0x00d2
            java.util.Locale r5 = java.util.Locale.US
            kotlin.jvm.internal.k.e(r5, r4)
            java.lang.String r1 = r1.toLowerCase(r5)
            kotlin.jvm.internal.k.e(r1, r3)
        L_0x00d2:
            java.lang.String r5 = "*"
            boolean r5 = d8.l.D(r1, r5, r2)
            if (r5 != 0) goto L_0x00df
            boolean r1 = kotlin.jvm.internal.k.a(r6, r1)
            goto L_0x012b
        L_0x00df:
            java.lang.String r5 = "*."
            boolean r7 = d8.s.A(r1, r5, r2)
            if (r7 == 0) goto L_0x00fc
            r7 = 42
            r8 = 4
            int r7 = d8.l.K(r1, r7, r0, r8)
            r9 = -1
            if (r7 == r9) goto L_0x00f2
            goto L_0x00fc
        L_0x00f2:
            int r7 = r6.length()
            int r10 = r1.length()
            if (r7 >= r10) goto L_0x00fe
        L_0x00fc:
            r1 = 0
            goto L_0x012b
        L_0x00fe:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0105
            goto L_0x00fc
        L_0x0105:
            java.lang.String r1 = r1.substring(r0)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.k.e(r1, r5)
            boolean r5 = d8.s.v(r6, r1, r2)
            if (r5 != 0) goto L_0x0115
            goto L_0x00fc
        L_0x0115:
            int r5 = r6.length()
            int r1 = r1.length()
            int r5 = r5 - r1
            if (r5 <= 0) goto L_0x012a
            int r5 = r5 - r0
            r1 = 46
            int r1 = d8.l.Q(r6, r5, r8, r1)
            if (r1 == r9) goto L_0x012a
            goto L_0x00fc
        L_0x012a:
            r1 = 1
        L_0x012b:
            if (r1 == 0) goto L_0x006e
        L_0x012d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E8.c.c(java.lang.String, java.security.cert.X509Certificate):boolean");
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        k.f(str, "host");
        k.f(sSLSession, "session");
        if (!b(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            k.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return c(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
