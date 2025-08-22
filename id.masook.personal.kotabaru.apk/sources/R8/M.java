package R8;

import A1.c;
import D8.a;
import Y1.e;
import a.C0252a;
import com.facebook.stetho.server.http.HttpHeaders;
import g6.V;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import q8.C1617A;
import q8.C1625I;
import q8.C1654t;
import q8.C1655u;
import q8.C1656v;
import q8.C1659y;
import q8.C1660z;

public final class M {

    /* renamed from: l  reason: collision with root package name */
    public static final char[] f5119l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m  reason: collision with root package name */
    public static final Pattern f5120m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a  reason: collision with root package name */
    public final String f5121a;

    /* renamed from: b  reason: collision with root package name */
    public final C1656v f5122b;

    /* renamed from: c  reason: collision with root package name */
    public String f5123c;

    /* renamed from: d  reason: collision with root package name */
    public C1655u f5124d;

    /* renamed from: e  reason: collision with root package name */
    public final a f5125e = new a(15);

    /* renamed from: f  reason: collision with root package name */
    public final e f5126f;

    /* renamed from: g  reason: collision with root package name */
    public C1659y f5127g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f5128h;

    /* renamed from: i  reason: collision with root package name */
    public final V f5129i;
    public final C1219j1 j;

    /* renamed from: k  reason: collision with root package name */
    public C1625I f5130k;

    public M(String str, C1656v vVar, String str2, C1654t tVar, C1659y yVar, boolean z9, boolean z10, boolean z11) {
        this.f5121a = str;
        this.f5122b = vVar;
        this.f5123c = str2;
        this.f5127g = yVar;
        this.f5128h = z9;
        if (tVar != null) {
            this.f5126f = tVar.c();
        } else {
            this.f5126f = new e(2);
        }
        if (z10) {
            this.j = new C1219j1(17);
        } else if (z11) {
            V v9 = new V(12);
            this.f5129i = v9;
            C1659y yVar2 = C1617A.f22383g;
            k.f(yVar2, "type");
            if (yVar2.f22635b.equals("multipart")) {
                v9.f16483c = yVar2;
                return;
            }
            throw new IllegalArgumentException(("multipart != " + yVar2).toString());
        }
    }

    public final void a(String str, String str2, boolean z9) {
        C1219j1 j1Var = this.j;
        if (z9) {
            j1Var.getClass();
            k.f(str, "name");
            ((ArrayList) j1Var.f19015b).add(F8.a.b(str, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", true, false, true, false, 83));
            ((ArrayList) j1Var.f19016c).add(F8.a.b(str2, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", true, false, true, false, 83));
            return;
        }
        j1Var.getClass();
        k.f(str, "name");
        ((ArrayList) j1Var.f19015b).add(F8.a.b(str, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
        ((ArrayList) j1Var.f19016c).add(F8.a.b(str2, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
    }

    public final void b(String str, String str2, boolean z9) {
        if (HttpHeaders.CONTENT_TYPE.equalsIgnoreCase(str)) {
            try {
                d8.k kVar = C1659y.f22632e;
                this.f5127g = C0252a.r(str2);
            } catch (IllegalArgumentException e9) {
                throw new IllegalArgumentException(c.j("Malformed content type: ", str2), e9);
            }
        } else {
            e eVar = this.f5126f;
            if (z9) {
                eVar.d(str, str2);
            } else {
                eVar.a(str, str2);
            }
        }
    }

    public final void c(C1654t tVar, C1625I i6) {
        V v9 = this.f5129i;
        v9.getClass();
        k.f(i6, "body");
        if (tVar.a(HttpHeaders.CONTENT_TYPE) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        } else if (tVar.a(HttpHeaders.CONTENT_LENGTH) == null) {
            ((ArrayList) v9.f16484d).add(new C1660z(tVar, i6));
        } else {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    public final void d(String str, String str2, boolean z9) {
        String str3 = this.f5123c;
        String str4 = null;
        if (str3 != null) {
            C1656v vVar = this.f5122b;
            C1655u h5 = vVar.h(str3);
            this.f5124d = h5;
            if (h5 != null) {
                this.f5123c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + vVar + ", Relative: " + this.f5123c);
            }
        }
        if (z9) {
            C1655u uVar = this.f5124d;
            uVar.getClass();
            k.f(str, "encodedName");
            if (uVar.f22621g == null) {
                uVar.f22621g = new ArrayList();
            }
            ArrayList arrayList = uVar.f22621g;
            k.c(arrayList);
            arrayList.add(F8.a.a(str, 0, 0, " \"'<>#&=", 83));
            ArrayList arrayList2 = uVar.f22621g;
            k.c(arrayList2);
            if (str2 != null) {
                str4 = F8.a.a(str2, 0, 0, " \"'<>#&=", 83);
            }
            arrayList2.add(str4);
            return;
        }
        C1655u uVar2 = this.f5124d;
        uVar2.getClass();
        k.f(str, "name");
        if (uVar2.f22621g == null) {
            uVar2.f22621g = new ArrayList();
        }
        ArrayList arrayList3 = uVar2.f22621g;
        k.c(arrayList3);
        arrayList3.add(F8.a.a(str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 91));
        ArrayList arrayList4 = uVar2.f22621g;
        k.c(arrayList4);
        if (str2 != null) {
            str4 = F8.a.a(str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", 91);
        }
        arrayList4.add(str4);
    }
}
