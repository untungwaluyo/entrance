package x1;

import D8.a;
import h0.C1015a;
import io.sentry.C1219j1;
import java.util.List;
import java.util.Locale;
import p1.h;
import v1.C1782a;
import v1.C1783b;
import v1.C1785d;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final List f24007a;

    /* renamed from: b  reason: collision with root package name */
    public final h f24008b;

    /* renamed from: c  reason: collision with root package name */
    public final String f24009c;

    /* renamed from: d  reason: collision with root package name */
    public final long f24010d;

    /* renamed from: e  reason: collision with root package name */
    public final int f24011e;

    /* renamed from: f  reason: collision with root package name */
    public final long f24012f;

    /* renamed from: g  reason: collision with root package name */
    public final String f24013g;

    /* renamed from: h  reason: collision with root package name */
    public final List f24014h;

    /* renamed from: i  reason: collision with root package name */
    public final C1785d f24015i;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f24016k;

    /* renamed from: l  reason: collision with root package name */
    public final int f24017l;

    /* renamed from: m  reason: collision with root package name */
    public final float f24018m;

    /* renamed from: n  reason: collision with root package name */
    public final float f24019n;

    /* renamed from: o  reason: collision with root package name */
    public final float f24020o;

    /* renamed from: p  reason: collision with root package name */
    public final float f24021p;

    /* renamed from: q  reason: collision with root package name */
    public final C1782a f24022q;

    /* renamed from: r  reason: collision with root package name */
    public final C1219j1 f24023r;

    /* renamed from: s  reason: collision with root package name */
    public final C1783b f24024s;

    /* renamed from: t  reason: collision with root package name */
    public final List f24025t;

    /* renamed from: u  reason: collision with root package name */
    public final int f24026u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f24027v;

    /* renamed from: w  reason: collision with root package name */
    public final C1015a f24028w;
    public final a x;

    /* renamed from: y  reason: collision with root package name */
    public final int f24029y;

    public e(List list, h hVar, String str, long j5, int i6, long j9, String str2, List list2, C1785d dVar, int i9, int i10, int i11, float f9, float f10, float f11, float f12, C1782a aVar, C1219j1 j1Var, List list3, int i12, C1783b bVar, boolean z9, C1015a aVar2, a aVar3, int i13) {
        this.f24007a = list;
        this.f24008b = hVar;
        this.f24009c = str;
        this.f24010d = j5;
        this.f24011e = i6;
        this.f24012f = j9;
        this.f24013g = str2;
        this.f24014h = list2;
        this.f24015i = dVar;
        this.j = i9;
        this.f24016k = i10;
        this.f24017l = i11;
        this.f24018m = f9;
        this.f24019n = f10;
        this.f24020o = f11;
        this.f24021p = f12;
        this.f24022q = aVar;
        this.f24023r = j1Var;
        this.f24025t = list3;
        this.f24026u = i12;
        this.f24024s = bVar;
        this.f24027v = z9;
        this.f24028w = aVar2;
        this.x = aVar3;
        this.f24029y = i13;
    }

    public final String a(String str) {
        int i6;
        StringBuilder b9 = z.e.b(str);
        b9.append(this.f24009c);
        b9.append("\n");
        h hVar = this.f24008b;
        e eVar = (e) hVar.f22005i.d(this.f24012f);
        if (eVar != null) {
            b9.append("\t\tParents: ");
            b9.append(eVar.f24009c);
            for (e eVar2 = (e) hVar.f22005i.d(eVar.f24012f); eVar2 != null; eVar2 = (e) hVar.f22005i.d(eVar2.f24012f)) {
                b9.append("->");
                b9.append(eVar2.f24009c);
            }
            b9.append(str);
            b9.append("\n");
        }
        List list = this.f24014h;
        if (!list.isEmpty()) {
            b9.append(str);
            b9.append("\tMasks: ");
            b9.append(list.size());
            b9.append("\n");
        }
        int i9 = this.j;
        if (!(i9 == 0 || (i6 = this.f24016k) == 0)) {
            b9.append(str);
            b9.append("\tBackground: ");
            b9.append(String.format(Locale.US, "%dx%d %X\n", new Object[]{Integer.valueOf(i9), Integer.valueOf(i6), Integer.valueOf(this.f24017l)}));
        }
        List list2 = this.f24007a;
        if (!list2.isEmpty()) {
            b9.append(str);
            b9.append("\tShapes:\n");
            for (Object next : list2) {
                b9.append(str);
                b9.append("\t\t");
                b9.append(next);
                b9.append("\n");
            }
        }
        return b9.toString();
    }

    public final String toString() {
        return a("");
    }
}
