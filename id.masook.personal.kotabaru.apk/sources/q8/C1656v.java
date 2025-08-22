package q8;

import F8.a;
import d8.l;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import r8.C1681c;

/* renamed from: q8.v  reason: case insensitive filesystem */
public final class C1656v {

    /* renamed from: a  reason: collision with root package name */
    public final String f22623a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22624b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22625c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22626d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22627e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f22628f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f22629g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22630h;

    /* renamed from: i  reason: collision with root package name */
    public final String f22631i;

    public C1656v(String str, String str2, String str3, String str4, int i6, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.f22623a = str;
        this.f22624b = str2;
        this.f22625c = str3;
        this.f22626d = str4;
        this.f22627e = i6;
        this.f22628f = arrayList;
        this.f22629g = arrayList2;
        this.f22630h = str5;
        this.f22631i = str6;
    }

    public final String a() {
        if (this.f22625c.length() == 0) {
            return "";
        }
        String str = this.f22631i;
        String substring = str.substring(l.K(str, ':', this.f22623a.length() + 3, 4) + 1, l.K(str, '@', 0, 6));
        k.e(substring, "substring(...)");
        return substring;
    }

    public final String b() {
        String str = this.f22631i;
        int K9 = l.K(str, '/', this.f22623a.length() + 3, 4);
        String substring = str.substring(K9, C1681c.e(K9, str.length(), str, "?#"));
        k.e(substring, "substring(...)");
        return substring;
    }

    public final ArrayList c() {
        String str = this.f22631i;
        int K9 = l.K(str, '/', this.f22623a.length() + 3, 4);
        int e9 = C1681c.e(K9, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (K9 < e9) {
            int i6 = K9 + 1;
            int f9 = C1681c.f(str, i6, e9, '/');
            String substring = str.substring(i6, f9);
            k.e(substring, "substring(...)");
            arrayList.add(substring);
            K9 = f9;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f22629g == null) {
            return null;
        }
        String str = this.f22631i;
        int K9 = l.K(str, '?', 0, 6) + 1;
        String substring = str.substring(K9, C1681c.f(str, K9, str.length(), '#'));
        k.e(substring, "substring(...)");
        return substring;
    }

    public final String e() {
        if (this.f22624b.length() == 0) {
            return "";
        }
        int length = this.f22623a.length() + 3;
        String str = this.f22631i;
        String substring = str.substring(length, C1681c.e(length, str.length(), str, ":@"));
        k.e(substring, "substring(...)");
        return substring;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1656v) || !k.a(((C1656v) obj).f22631i, this.f22631i)) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        return k.a(this.f22623a, "https");
    }

    public final C1655u g() {
        int i6;
        ArrayList arrayList;
        C1655u uVar = new C1655u();
        String str = this.f22623a;
        uVar.f22615a = str;
        uVar.f22616b = e();
        uVar.f22617c = a();
        uVar.f22618d = this.f22626d;
        k.f(str, "scheme");
        int i9 = -1;
        if (str.equals("http")) {
            i6 = 80;
        } else if (str.equals("https")) {
            i6 = 443;
        } else {
            i6 = -1;
        }
        int i10 = this.f22627e;
        if (i10 != i6) {
            i9 = i10;
        }
        uVar.f22619e = i9;
        ArrayList arrayList2 = uVar.f22620f;
        arrayList2.clear();
        arrayList2.addAll(c());
        String d9 = d();
        String str2 = null;
        if (d9 != null) {
            arrayList = C1655u.g(a.a(d9, 0, 0, " \"'<>#", 83));
        } else {
            arrayList = null;
        }
        uVar.f22621g = arrayList;
        if (this.f22630h != null) {
            String str3 = this.f22631i;
            str2 = str3.substring(l.K(str3, '#', 0, 6) + 1);
            k.e(str2, "substring(...)");
        }
        uVar.f22622h = str2;
        return uVar;
    }

    public final C1655u h(String str) {
        k.f(str, "link");
        try {
            C1655u uVar = new C1655u();
            uVar.d(this, str);
            return uVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int hashCode() {
        return this.f22631i.hashCode();
    }

    public final String i() {
        C1655u h5 = h("/...");
        k.c(h5);
        h5.f22616b = a.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        h5.f22617c = a.a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        return h5.a().f22631i;
    }

    public final URI j() {
        String str;
        String str2;
        C1655u g5 = g();
        String str3 = g5.f22618d;
        String str4 = null;
        if (str3 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            k.e(compile, "compile(...)");
            str = compile.matcher(str3).replaceAll("");
            k.e(str, "replaceAll(...)");
        } else {
            str = null;
        }
        g5.f22618d = str;
        ArrayList arrayList = g5.f22620f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.set(i6, a.a((String) arrayList.get(i6), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = g5.f22621g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i9 = 0; i9 < size2; i9++) {
                String str5 = (String) arrayList2.get(i9);
                if (str5 != null) {
                    str2 = a.a(str5, 0, 0, "\\^`{|}", 67);
                } else {
                    str2 = null;
                }
                arrayList2.set(i9, str2);
            }
        }
        String str6 = g5.f22622h;
        if (str6 != null) {
            str4 = a.a(str6, 0, 0, " \"#<>\\^`{|}", 35);
        }
        g5.f22622h = str4;
        String uVar = g5.toString();
        try {
            return new URI(uVar);
        } catch (URISyntaxException e9) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                k.e(compile2, "compile(...)");
                k.f(uVar, "input");
                String replaceAll = compile2.matcher(uVar).replaceAll("");
                k.e(replaceAll, "replaceAll(...)");
                URI create = URI.create(replaceAll);
                k.c(create);
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e9);
            }
        }
    }

    public final String toString() {
        return this.f22631i;
    }
}
