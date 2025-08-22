package com.facetec.sdk;

import android.os.Process;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class nt {

    /* renamed from: a  reason: collision with root package name */
    public static final nt f12060a = e("TLS_RSA_WITH_AES_128_CBC_SHA");

    /* renamed from: b  reason: collision with root package name */
    public static final nt f12061b = e("TLS_RSA_WITH_AES_256_CBC_SHA");

    /* renamed from: c  reason: collision with root package name */
    public static final nt f12062c = e("TLS_RSA_WITH_AES_128_GCM_SHA256");

    /* renamed from: d  reason: collision with root package name */
    public static final nt f12063d = e("SSL_RSA_WITH_3DES_EDE_CBC_SHA");

    /* renamed from: e  reason: collision with root package name */
    static final Comparator<String> f12064e = new Comparator<String>() {

        /* renamed from: b  reason: collision with root package name */
        public static int f12079b;

        /* renamed from: e  reason: collision with root package name */
        public static int f12080e;

        public static int d() {
            int i6 = f12079b;
            int i9 = i6 % 5466652;
            f12079b = i6 + 1;
            if (i9 != 0) {
                return f12080e;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f12080e = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public final /* synthetic */ int compare(Object obj, Object obj2) {
            String str = (String) obj;
            String str2 = (String) obj2;
            int min = Math.min(str.length(), str2.length());
            int i6 = 4;
            while (i6 < min) {
                char charAt = str.charAt(i6);
                char charAt2 = str2.charAt(i6);
                if (charAt == charAt2) {
                    i6++;
                } else if (charAt < charAt2) {
                    return -1;
                } else {
                    return 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length == length2) {
                return 0;
            }
            if (length < length2) {
                return -1;
            }
            return 1;
        }
    };

    /* renamed from: f  reason: collision with root package name */
    public static final nt f12065f = e("TLS_RSA_WITH_AES_256_GCM_SHA384");

    /* renamed from: g  reason: collision with root package name */
    public static final nt f12066g = e("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");

    /* renamed from: h  reason: collision with root package name */
    public static final nt f12067h = e("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");

    /* renamed from: i  reason: collision with root package name */
    public static final nt f12068i = e("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
    public static final nt j = e("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");

    /* renamed from: k  reason: collision with root package name */
    public static final nt f12069k = e("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");

    /* renamed from: l  reason: collision with root package name */
    public static final nt f12070l = e("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");

    /* renamed from: m  reason: collision with root package name */
    public static final nt f12071m = e("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");

    /* renamed from: n  reason: collision with root package name */
    public static final nt f12072n = e("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");

    /* renamed from: o  reason: collision with root package name */
    public static final nt f12073o = e("TLS_AES_128_GCM_SHA256");

    /* renamed from: p  reason: collision with root package name */
    public static final nt f12074p = e("TLS_CHACHA20_POLY1305_SHA256");

    /* renamed from: q  reason: collision with root package name */
    public static final nt f12075q = e("TLS_AES_256_CCM_8_SHA256");

    /* renamed from: s  reason: collision with root package name */
    public static final nt f12076s = e("TLS_AES_256_GCM_SHA384");

    /* renamed from: t  reason: collision with root package name */
    public static final nt f12077t = e("TLS_AES_128_CCM_SHA256");
    private static final Map<String, nt> x = new LinkedHashMap();

    /* renamed from: r  reason: collision with root package name */
    final String f12078r;

    static {
        e("SSL_RSA_WITH_NULL_MD5");
        e("SSL_RSA_WITH_NULL_SHA");
        e("SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        e("SSL_RSA_WITH_RC4_128_MD5");
        e("SSL_RSA_WITH_RC4_128_SHA");
        e("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        e("SSL_RSA_WITH_DES_CBC_SHA");
        e("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        e("SSL_DHE_DSS_WITH_DES_CBC_SHA");
        e("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        e("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        e("SSL_DHE_RSA_WITH_DES_CBC_SHA");
        e("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        e("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        e("SSL_DH_anon_WITH_RC4_128_MD5");
        e("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        e("SSL_DH_anon_WITH_DES_CBC_SHA");
        e("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        e("TLS_KRB5_WITH_DES_CBC_SHA");
        e("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        e("TLS_KRB5_WITH_RC4_128_SHA");
        e("TLS_KRB5_WITH_DES_CBC_MD5");
        e("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        e("TLS_KRB5_WITH_RC4_128_MD5");
        e("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        e("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        e("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        e("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        e("TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        e("TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        e("TLS_DH_anon_WITH_AES_128_CBC_SHA");
        e("TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        e("TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        e("TLS_DH_anon_WITH_AES_256_CBC_SHA");
        e("TLS_RSA_WITH_NULL_SHA256");
        e("TLS_RSA_WITH_AES_128_CBC_SHA256");
        e("TLS_RSA_WITH_AES_256_CBC_SHA256");
        e("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        e("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        e("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        e("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        e("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        e("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        e("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        e("TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        e("TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        e("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        e("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        e("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        e("TLS_PSK_WITH_RC4_128_SHA");
        e("TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        e("TLS_PSK_WITH_AES_128_CBC_SHA");
        e("TLS_PSK_WITH_AES_256_CBC_SHA");
        e("TLS_RSA_WITH_SEED_CBC_SHA");
        e("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        e("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        e("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        e("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        e("TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        e("TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        e("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        e("TLS_FALLBACK_SCSV");
        e("TLS_ECDH_ECDSA_WITH_NULL_SHA");
        e("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        e("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        e("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        e("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        e("TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        e("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        e("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        e("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        e("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        e("TLS_ECDH_RSA_WITH_NULL_SHA");
        e("TLS_ECDH_RSA_WITH_RC4_128_SHA");
        e("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        e("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        e("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        e("TLS_ECDHE_RSA_WITH_NULL_SHA");
        e("TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        e("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        e("TLS_ECDH_anon_WITH_NULL_SHA");
        e("TLS_ECDH_anon_WITH_RC4_128_SHA");
        e("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        e("TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        e("TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        e("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        e("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        e("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        e("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        e("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        e("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        e("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        e("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        e("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        e("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        e("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        e("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        e("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        e("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        e("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        e("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256");
    }

    private nt(String str) {
        str.getClass();
        this.f12078r = str;
    }

    public static List<nt> b(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String d9 : strArr) {
            arrayList.add(d(d9));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static synchronized nt d(String str) {
        nt ntVar;
        String str2;
        synchronized (nt.class) {
            try {
                Map<String, nt> map = x;
                ntVar = map.get(str);
                if (ntVar == null) {
                    if (str.startsWith("TLS_")) {
                        StringBuilder sb = new StringBuilder("SSL_");
                        sb.append(str.substring(4));
                        str2 = sb.toString();
                    } else if (str.startsWith("SSL_")) {
                        StringBuilder sb2 = new StringBuilder("TLS_");
                        sb2.append(str.substring(4));
                        str2 = sb2.toString();
                    } else {
                        str2 = str;
                    }
                    ntVar = map.get(str2);
                    if (ntVar == null) {
                        ntVar = new nt(str);
                    }
                    map.put(str, ntVar);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return ntVar;
    }

    private static nt e(String str) {
        nt ntVar = new nt(str);
        x.put(str, ntVar);
        return ntVar;
    }

    public final String toString() {
        return this.f12078r;
    }
}
