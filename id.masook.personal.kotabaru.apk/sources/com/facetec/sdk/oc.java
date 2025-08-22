package com.facetec.sdk;

import android.os.Process;
import android.support.v4.media.session.h;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class oc {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f12128a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b  reason: collision with root package name */
    final String f12129b;

    /* renamed from: c  reason: collision with root package name */
    final int f12130c;

    /* renamed from: d  reason: collision with root package name */
    final String f12131d;

    /* renamed from: e  reason: collision with root package name */
    public final List<String> f12132e;

    /* renamed from: f  reason: collision with root package name */
    private final String f12133f;

    /* renamed from: g  reason: collision with root package name */
    private final String f12134g;

    /* renamed from: h  reason: collision with root package name */
    private final String f12135h;

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f12136i;
    private final String j;

    public static final class e {

        /* renamed from: g  reason: collision with root package name */
        public static int f12137g;
        public static int j;

        /* renamed from: a  reason: collision with root package name */
        String f12138a = "";

        /* renamed from: b  reason: collision with root package name */
        int f12139b = -1;

        /* renamed from: c  reason: collision with root package name */
        String f12140c;

        /* renamed from: d  reason: collision with root package name */
        String f12141d = "";

        /* renamed from: e  reason: collision with root package name */
        String f12142e;

        /* renamed from: f  reason: collision with root package name */
        List<String> f12143f;

        /* renamed from: h  reason: collision with root package name */
        String f12144h;

        /* renamed from: i  reason: collision with root package name */
        final List<String> f12145i;

        public e() {
            ArrayList arrayList = new ArrayList();
            this.f12145i = arrayList;
            arrayList.add("");
        }

        private static int b(String str, int i6, int i9) {
            if (i9 - i6 < 2) {
                return -1;
            }
            char charAt = str.charAt(i6);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i6++;
                    if (i6 >= i9) {
                        break;
                    }
                    char charAt2 = str.charAt(i6);
                    if ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && !((charAt2 >= '0' && charAt2 <= '9') || charAt2 == '+' || charAt2 == '-' || charAt2 == '.'))) {
                        if (charAt2 == ':') {
                            return i6;
                        }
                    }
                }
            }
            return -1;
        }

        private static int e(String str, int i6, int i9) {
            int i10 = 0;
            while (i6 < i9) {
                char charAt = str.charAt(i6);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i10++;
                i6++;
            }
            return i10;
        }

        private static int j(String str, int i6, int i9) {
            try {
                int parseInt = Integer.parseInt(oc.a(str, i6, i9, "", false, false, false, true, (Charset) null));
                if (parseInt <= 0 || parseInt > 65535) {
                    return -1;
                }
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }

        public final oc a() {
            if (this.f12142e == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.f12140c != null) {
                return new oc(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        public final e c(String str) {
            this.f12143f = str != null ? oc.d(oc.e(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public final int d() {
            int i6 = this.f12139b;
            return i6 != -1 ? i6 : oc.a(this.f12142e);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f12142e;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.f12141d.isEmpty() || !this.f12138a.isEmpty()) {
                sb.append(this.f12141d);
                if (!this.f12138a.isEmpty()) {
                    sb.append(':');
                    sb.append(this.f12138a);
                }
                sb.append('@');
            }
            String str2 = this.f12140c;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.f12140c);
                    sb.append(']');
                } else {
                    sb.append(this.f12140c);
                }
            }
            if (!(this.f12139b == -1 && this.f12142e == null)) {
                int d9 = d();
                String str3 = this.f12142e;
                if (str3 == null || d9 != oc.a(str3)) {
                    sb.append(':');
                    sb.append(d9);
                }
            }
            oc.d(sb, this.f12145i);
            if (this.f12143f != null) {
                sb.append('?');
                oc.b(sb, this.f12143f);
            }
            if (this.f12144h != null) {
                sb.append('#');
                sb.append(this.f12144h);
            }
            return sb.toString();
        }

        private void d(String str, int i6, int i9) {
            if (i6 != i9) {
                char charAt = str.charAt(i6);
                if (charAt == '/' || charAt == '\\') {
                    this.f12145i.clear();
                    this.f12145i.add("");
                    i6++;
                } else {
                    List<String> list = this.f12145i;
                    list.set(list.size() - 1, "");
                }
                while (i6 < i9) {
                    int c9 = or.c(str, i6, i9, "/\\");
                    boolean z9 = c9 < i9;
                    a(str, i6, c9, z9);
                    if (z9) {
                        c9++;
                    }
                    i6 = c9;
                }
            }
        }

        public static int b() {
            int i6 = f12137g;
            int i9 = i6 % 5966838;
            f12137g = i6 + 1;
            if (i9 != 0) {
                return j;
            }
            int myUid = Process.myUid();
            j = myUid;
            return myUid;
        }

        private void c() {
            List<String> list = this.f12145i;
            if (!list.remove(list.size() - 1).isEmpty() || this.f12145i.isEmpty()) {
                this.f12145i.add("");
                return;
            }
            List<String> list2 = this.f12145i;
            list2.set(list2.size() - 1, "");
        }

        public final e a(oc ocVar, String str) {
            int c9;
            int i6;
            oc ocVar2 = ocVar;
            String str2 = str;
            int c10 = or.c(str2, 0, str.length());
            int d9 = or.d(str2, c10, str.length());
            int b9 = b(str2, c10, d9);
            if (b9 != -1) {
                if (str.regionMatches(true, c10, "https:", 0, 6)) {
                    this.f12142e = "https";
                    c10 += 6;
                } else if (str.regionMatches(true, c10, "http:", 0, 5)) {
                    this.f12142e = "http";
                    c10 += 5;
                } else {
                    StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    sb.append(str2.substring(0, b9));
                    sb.append("'");
                    throw new IllegalArgumentException(sb.toString());
                }
            } else if (ocVar2 != null) {
                this.f12142e = ocVar2.f12131d;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int e9 = e(str2, c10, d9);
            char c11 = '?';
            char c12 = '#';
            if (e9 >= 2 || ocVar2 == null || !ocVar2.f12131d.equals(this.f12142e)) {
                int i9 = c10 + e9;
                boolean z9 = false;
                boolean z10 = false;
                while (true) {
                    c9 = or.c(str2, i9, d9, "@/\\?#");
                    char charAt = c9 != d9 ? str2.charAt(c9) : 65535;
                    if (charAt == 65535 || charAt == c12 || charAt == '/' || charAt == '\\' || charAt == c11) {
                        int i10 = c9;
                        int a3 = a(str2, i9, i10);
                        int i11 = a3 + 1;
                    } else if (charAt == '@') {
                        if (!z9) {
                            int d10 = or.d(str2, i9, c9, ':');
                            int i12 = d10;
                            String str3 = "%40";
                            i6 = c9;
                            String a7 = oc.a(str, i9, d10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                            if (z10) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(this.f12141d);
                                sb2.append(str3);
                                sb2.append(a7);
                                a7 = sb2.toString();
                            }
                            this.f12141d = a7;
                            if (i12 != i6) {
                                this.f12138a = oc.a(str, i12 + 1, i6, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                                z9 = true;
                            }
                            z10 = true;
                        } else {
                            i6 = c9;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f12138a);
                            sb3.append("%40");
                            sb3.append(oc.a(str, i9, i6, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null));
                            this.f12138a = sb3.toString();
                        }
                        i9 = i6 + 1;
                        c11 = '?';
                        c12 = '#';
                    }
                }
                int i102 = c9;
                int a32 = a(str2, i9, i102);
                int i112 = a32 + 1;
                if (i112 < i102) {
                    this.f12140c = c(str2, i9, a32);
                    int j5 = j(str2, i112, i102);
                    this.f12139b = j5;
                    if (j5 == -1) {
                        StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                        sb4.append(str2.substring(i112, i102));
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString());
                    }
                } else {
                    this.f12140c = c(str2, i9, a32);
                    this.f12139b = oc.a(this.f12142e);
                }
                if (this.f12140c != null) {
                    c10 = i102;
                } else {
                    StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                    sb5.append(str2.substring(i9, a32));
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString());
                }
            } else {
                this.f12141d = ocVar.a();
                this.f12138a = ocVar.e();
                this.f12140c = ocVar2.f12129b;
                this.f12139b = ocVar2.f12130c;
                this.f12145i.clear();
                this.f12145i.addAll(ocVar.j());
                if (c10 == d9 || str2.charAt(c10) == '#') {
                    c(ocVar.g());
                }
            }
            int c13 = or.c(str2, c10, d9, "?#");
            d(str2, c10, c13);
            if (c13 < d9 && str2.charAt(c13) == '?') {
                int d11 = or.d(str2, c13, d9, '#');
                this.f12143f = oc.d(oc.a(str, c13 + 1, d11, " \"'<>#", true, false, true, true, (Charset) null));
                c13 = d11;
            }
            if (c13 < d9 && str2.charAt(c13) == '#') {
                this.f12144h = oc.a(str, 1 + c13, d9, "", true, false, false, false, (Charset) null);
            }
            return this;
        }

        public static String c(String str, int i6, int i9) {
            return or.c(oc.c(str, i6, i9, false));
        }

        private static boolean d(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private void a(String str, int i6, int i9, boolean z9) {
            String a3 = oc.a(str, i6, i9, " \"<>^`{}|/\\?#", true, false, false, true, (Charset) null);
            if (!d(a3)) {
                if (a(a3)) {
                    c();
                    return;
                }
                List<String> list = this.f12145i;
                if (list.get(list.size() - 1).isEmpty()) {
                    List<String> list2 = this.f12145i;
                    list2.set(list2.size() - 1, a3);
                } else {
                    this.f12145i.add(a3);
                }
                if (z9) {
                    this.f12145i.add("");
                }
            }
        }

        private static boolean a(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private static int a(String str, int i6, int i9) {
            while (i6 < i9) {
                char charAt = str.charAt(i6);
                if (charAt == ':') {
                    return i6;
                }
                if (charAt == '[') {
                    do {
                        i6++;
                        if (i6 >= i9) {
                            break;
                        }
                    } while (str.charAt(i6) == ']');
                }
                i6++;
            }
            return i9;
        }
    }

    public oc(e eVar) {
        List<String> list;
        this.f12131d = eVar.f12142e;
        this.f12134g = b(eVar.f12141d, false);
        this.f12135h = b(eVar.f12138a, false);
        this.f12129b = eVar.f12140c;
        this.f12130c = eVar.d();
        this.f12136i = a(eVar.f12145i, false);
        List<String> list2 = eVar.f12143f;
        String str = null;
        if (list2 != null) {
            list = a(list2, true);
        } else {
            list = null;
        }
        this.f12132e = list;
        String str2 = eVar.f12144h;
        this.j = str2 != null ? b(str2, false) : str;
        this.f12133f = eVar.toString();
    }

    public static void d(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            sb.append('/');
            sb.append(list.get(i6));
        }
    }

    public final String a() {
        if (this.f12134g.isEmpty()) {
            return "";
        }
        int length = this.f12131d.length() + 3;
        String str = this.f12133f;
        return this.f12133f.substring(length, or.c(str, length, str.length(), ":@"));
    }

    public final boolean b() {
        return this.f12131d.equals("https");
    }

    public final String c() {
        return this.f12131d;
    }

    public final String e() {
        if (this.f12135h.isEmpty()) {
            return "";
        }
        int indexOf = this.f12133f.indexOf(64);
        return this.f12133f.substring(this.f12133f.indexOf(58, this.f12131d.length() + 3) + 1, indexOf);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oc) || !((oc) obj).f12133f.equals(this.f12133f)) {
            return false;
        }
        return true;
    }

    public final String f() {
        int indexOf = this.f12133f.indexOf(47, this.f12131d.length() + 3);
        String str = this.f12133f;
        return this.f12133f.substring(indexOf, or.c(str, indexOf, str.length(), "?#"));
    }

    public final String g() {
        if (this.f12132e == null) {
            return null;
        }
        int indexOf = this.f12133f.indexOf(63) + 1;
        String str = this.f12133f;
        return this.f12133f.substring(indexOf, or.d(str, indexOf, str.length(), '#'));
    }

    public final int h() {
        return this.f12130c;
    }

    public final int hashCode() {
        return this.f12133f.hashCode();
    }

    public final String i() {
        return this.f12129b;
    }

    public final List<String> j() {
        int indexOf = this.f12133f.indexOf(47, this.f12131d.length() + 3);
        String str = this.f12133f;
        int c9 = or.c(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < c9) {
            int i6 = indexOf + 1;
            int d9 = or.d(this.f12133f, i6, c9, '/');
            arrayList.add(this.f12133f.substring(i6, d9));
            indexOf = d9;
        }
        return arrayList;
    }

    public final String toString() {
        return this.f12133f;
    }

    public static void b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6 += 2) {
            String str = list.get(i6);
            String str2 = list.get(i6 + 1);
            if (i6 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public final e c(String str) {
        try {
            return new e().a(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String c(String str, int i6, int i9, boolean z9) {
        for (int i10 = i6; i10 < i9; i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '%' || (charAt == '+' && z9)) {
                qx qxVar = new qx();
                qxVar.d(str, i6, i10);
                d(qxVar, str, i10, i9, z9);
                return qxVar.l();
            }
        }
        return str.substring(i6, i9);
    }

    public static List<String> d(String str) {
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 <= str.length()) {
            int indexOf = str.indexOf(38, i6);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i6);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i6, indexOf));
                arrayList.add((Object) null);
            } else {
                arrayList.add(str.substring(i6, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i6 = indexOf + 1;
        }
        return arrayList;
    }

    public static int a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static String e(String str, String str2, Charset charset) {
        return a(str, 0, str.length(), str2, false, false, true, true, charset);
    }

    private static List<String> a(List<String> list, boolean z9) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            String str = list.get(i6);
            arrayList.add(str != null ? b(str, z9) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String e(String str, String str2, boolean z9, boolean z10, boolean z11, boolean z12) {
        return a(str, 0, str.length(), str2, z9, z10, z11, z12, (Charset) null);
    }

    public static oc b(String str) {
        return new e().a((oc) null, str).a();
    }

    private static String b(String str, boolean z9) {
        return c(str, 0, str.length(), z9);
    }

    private static boolean a(String str, int i6, int i9) {
        int i10 = i6 + 2;
        if (i10 >= i9 || str.charAt(i6) != '%' || or.a(str.charAt(i6 + 1)) == -1 || or.a(str.charAt(i10)) == -1) {
            return false;
        }
        return true;
    }

    private static void d(qx qxVar, String str, int i6, int i9, boolean z9) {
        int i10;
        while (i6 < i9) {
            int codePointAt = str.codePointAt(i6);
            if (codePointAt == 37 && (i10 = i6 + 2) < i9) {
                int a3 = or.a(str.charAt(i6 + 1));
                int a7 = or.a(str.charAt(i10));
                if (!(a3 == -1 || a7 == -1)) {
                    qxVar.h((a3 << 4) + a7);
                    i6 = i10;
                    i6 += Character.charCount(codePointAt);
                }
            } else if (codePointAt == 43 && z9) {
                qxVar.h(32);
                i6 += Character.charCount(codePointAt);
            }
            qxVar.c(codePointAt);
            i6 += Character.charCount(codePointAt);
        }
    }

    public static String a(String str, int i6, int i9, String str2, boolean z9, boolean z10, boolean z11, boolean z12, Charset charset) {
        String str3 = str;
        int i10 = i9;
        String str4 = str2;
        Charset charset2 = charset;
        int i11 = i6;
        while (i11 < i10) {
            int codePointAt = str3.codePointAt(i11);
            int i12 = 43;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z12) || str4.indexOf(codePointAt) != -1 || ((codePointAt == 37 && (!z9 || (z10 && !a(str3, i11, i10)))) || (codePointAt == 43 && z11)))) {
                qx qxVar = new qx();
                qxVar.d(str3, i6, i11);
                qx qxVar2 = null;
                while (i11 < i10) {
                    int codePointAt2 = str3.codePointAt(i11);
                    if (!z9 || !(codePointAt2 == 9 || codePointAt2 == 10 || codePointAt2 == 12 || codePointAt2 == 13)) {
                        if (codePointAt2 == i12 && z11) {
                            qxVar.c(z9 ? "+" : "%2B");
                        } else if (codePointAt2 < 32 || codePointAt2 == 127 || ((codePointAt2 >= 128 && z12) || str4.indexOf(codePointAt2) != -1 || (codePointAt2 == 37 && (!z9 || (z10 && !a(str3, i11, i10)))))) {
                            if (qxVar2 == null) {
                                qxVar2 = new qx();
                            }
                            if (charset2 == null || charset2.equals(or.f12339c)) {
                                qxVar2.c(codePointAt2);
                            } else {
                                int charCount = Character.charCount(codePointAt2) + i11;
                                if (i11 < 0) {
                                    throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i11)));
                                } else if (charCount < i11) {
                                    StringBuilder sb = new StringBuilder("endIndex < beginIndex: ");
                                    sb.append(charCount);
                                    sb.append(" < ");
                                    sb.append(i11);
                                    throw new IllegalArgumentException(sb.toString());
                                } else if (charCount > str.length()) {
                                    StringBuilder r7 = h.r(charCount, "endIndex > string.length: ", " > ");
                                    r7.append(str.length());
                                    throw new IllegalArgumentException(r7.toString());
                                } else if (charset2.equals(rp.f13049a)) {
                                    qxVar2.d(str3, i11, charCount);
                                } else {
                                    byte[] bytes = str3.substring(i11, charCount).getBytes(charset2);
                                    qxVar2.a(bytes, 0, bytes.length);
                                }
                            }
                            while (!qxVar2.a()) {
                                byte f9 = qxVar2.f();
                                qxVar.h(37);
                                char[] cArr = f12128a;
                                qxVar.h((int) cArr[((f9 & 255) >> 4) & 15]);
                                qxVar.h((int) cArr[f9 & 15]);
                            }
                        } else {
                            qxVar.c(codePointAt2);
                        }
                    }
                    i11 += Character.charCount(codePointAt2);
                    i12 = 43;
                }
                return qxVar.l();
            }
            i11 += Character.charCount(codePointAt);
        }
        int i13 = i6;
        return str.substring(i6, i9);
    }

    public final URI d() {
        String str;
        e eVar = new e();
        eVar.f12142e = this.f12131d;
        eVar.f12141d = a();
        eVar.f12138a = e();
        eVar.f12140c = this.f12129b;
        eVar.f12139b = this.f12130c != a(this.f12131d) ? this.f12130c : -1;
        eVar.f12145i.clear();
        eVar.f12145i.addAll(j());
        eVar.c(g());
        if (this.j == null) {
            str = null;
        } else {
            str = this.f12133f.substring(this.f12133f.indexOf(35) + 1);
        }
        eVar.f12144h = str;
        int size = eVar.f12145i.size();
        for (int i6 = 0; i6 < size; i6++) {
            eVar.f12145i.set(i6, e(eVar.f12145i.get(i6), "[]", true, true, false, true));
        }
        List<String> list = eVar.f12143f;
        if (list != null) {
            int size2 = list.size();
            for (int i9 = 0; i9 < size2; i9++) {
                String str2 = eVar.f12143f.get(i9);
                if (str2 != null) {
                    eVar.f12143f.set(i9, e(str2, "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str3 = eVar.f12144h;
        if (str3 != null) {
            eVar.f12144h = e(str3, " \"#<>\\^`{|}", true, true, false, false);
        }
        String eVar2 = eVar.toString();
        try {
            return new URI(eVar2);
        } catch (URISyntaxException e9) {
            try {
                return URI.create(eVar2.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e9);
            }
        }
    }
}
