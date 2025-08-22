package com.facetec.sdk;

import com.facebook.stetho.server.http.HttpHeaders;

public final class pm {
    static {
        qz.b("\"\\");
        qz.b("\t ,=");
    }

    public static boolean a(oo ooVar) {
        if (ooVar.d().d().equals("HEAD")) {
            return false;
        }
        int b9 = ooVar.b();
        if (((b9 >= 100 && b9 < 200) || b9 == 204 || b9 == 304) && d(ooVar) == -1 && !"chunked".equalsIgnoreCase(ooVar.e("Transfer-Encoding"))) {
            return false;
        }
        return true;
    }

    public static void c(nv nvVar, oc ocVar, od odVar) {
        if (nvVar != nv.f12081e) {
            nw.d(ocVar, odVar).isEmpty();
        }
    }

    public static long d(oo ooVar) {
        return d(ooVar.e().b(HttpHeaders.CONTENT_LENGTH));
    }

    public static int e(String str, int i6) {
        while (i6 < str.length() && ((r0 = str.charAt(i6)) == ' ' || r0 == 9)) {
            i6++;
        }
        return i6;
    }

    private static long d(String str) {
        if (str == null) {
            return -1;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static int c(String str, int i6) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i6;
        }
    }

    public static int a(String str, int i6, String str2) {
        while (i6 < str.length() && str2.indexOf(str.charAt(i6)) == -1) {
            i6++;
        }
        return i6;
    }
}
