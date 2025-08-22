package com.facetec.sdk;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

public final class qs implements HostnameVerifier {

    /* renamed from: b  reason: collision with root package name */
    public static final qs f12908b = new qs();

    private qs() {
    }

    private static boolean a(String str, X509Certificate x509Certificate) {
        List<String> d9 = d(x509Certificate, 7);
        int size = d9.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (str.equalsIgnoreCase(d9.get(i6))) {
                return true;
            }
        }
        return false;
    }

    public static List<String> b(X509Certificate x509Certificate) {
        List<String> d9 = d(x509Certificate, 7);
        List<String> d10 = d(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(d10.size() + d9.size());
        arrayList.addAll(d9);
        arrayList.addAll(d10);
        return arrayList;
    }

    private static boolean d(String str, X509Certificate x509Certificate) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (String e9 : d(x509Certificate, 2)) {
            if (e(lowerCase, e9)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(String str, X509Certificate x509Certificate) {
        if (or.d(str)) {
            return a(str, x509Certificate);
        }
        return d(str, x509Certificate);
    }

    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return e(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    private static boolean e(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            if (length <= 0 || str.lastIndexOf(46, length - 1) == -1) {
                return true;
            }
            return false;
        }
        return false;
    }

    private static List<String> d(X509Certificate x509Certificate, int i6) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List next : subjectAlternativeNames) {
                if (!(next == null || next.size() < 2 || (num = (Integer) next.get(0)) == null || num.intValue() != i6 || (str = (String) next.get(1)) == null)) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }
}
