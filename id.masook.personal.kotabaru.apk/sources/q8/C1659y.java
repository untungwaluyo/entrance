package q8;

import V3.b;
import d8.k;
import d8.s;
import java.nio.charset.Charset;

/* renamed from: q8.y  reason: case insensitive filesystem */
public final class C1659y {

    /* renamed from: e  reason: collision with root package name */
    public static final k f22632e = new k("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: f  reason: collision with root package name */
    public static final k f22633f = new k(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a  reason: collision with root package name */
    public final String f22634a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22635b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22636c;

    /* renamed from: d  reason: collision with root package name */
    public final String[] f22637d;

    public C1659y(String str, String str2, String str3, String[] strArr) {
        kotlin.jvm.internal.k.f(str, "mediaType");
        kotlin.jvm.internal.k.f(strArr, "parameterNamesAndValues");
        this.f22634a = str;
        this.f22635b = str2;
        this.f22636c = str3;
        this.f22637d = strArr;
    }

    public static Charset a(C1659y yVar) {
        String str;
        String[] strArr = yVar.f22637d;
        int i6 = 0;
        int u9 = b.u(0, strArr.length - 1, 2);
        if (u9 >= 0) {
            while (true) {
                if (!s.w(strArr[i6], "charset", true)) {
                    if (i6 == u9) {
                        break;
                    }
                    i6 += 2;
                } else {
                    str = strArr[i6 + 1];
                    break;
                }
            }
        }
        str = null;
        if (str == null) {
            return null;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1659y) || !kotlin.jvm.internal.k.a(((C1659y) obj).f22634a, this.f22634a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f22634a.hashCode();
    }

    public final String toString() {
        return this.f22634a;
    }
}
