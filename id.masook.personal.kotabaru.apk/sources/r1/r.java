package r1;

import B1.g;
import android.graphics.ColorFilter;
import android.graphics.Path;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import s1.C1710a;
import s1.n;
import u1.C1755e;
import w1.C1822n;
import x1.b;

public final class r implements m, C1710a, k {

    /* renamed from: a  reason: collision with root package name */
    public final Path f22777a = new Path();

    /* renamed from: b  reason: collision with root package name */
    public final String f22778b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f22779c;

    /* renamed from: d  reason: collision with root package name */
    public final u f22780d;

    /* renamed from: e  reason: collision with root package name */
    public final n f22781e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f22782f;

    /* renamed from: g  reason: collision with root package name */
    public final h1.n f22783g = new h1.n();

    public r(u uVar, b bVar, C1822n nVar) {
        this.f22778b = nVar.f23866a;
        this.f22779c = nVar.f23869d;
        this.f22780d = uVar;
        n nVar2 = new n((List) nVar.f23868c.f2148b);
        this.f22781e = nVar2;
        bVar.d(nVar2);
        nVar2.a(this);
    }

    public final void b() {
        this.f22782f = false;
        this.f22780d.invalidateSelf();
    }

    public final void c(List list, List list2) {
        ArrayList arrayList = null;
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i6 < arrayList2.size()) {
                c cVar = (c) arrayList2.get(i6);
                if (cVar instanceof t) {
                    t tVar = (t) cVar;
                    if (tVar.f22791c == 1) {
                        this.f22783g.f16896a.add(tVar);
                        tVar.d(this);
                        i6++;
                    }
                }
                if (cVar instanceof q) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    q qVar = (q) cVar;
                    qVar.f22775b.a(this);
                    arrayList.add(qVar);
                }
                i6++;
            } else {
                this.f22781e.f23167m = arrayList;
                return;
            }
        }
    }

    public final Path e() {
        boolean z9 = this.f22782f;
        Path path = this.f22777a;
        n nVar = this.f22781e;
        if (z9 && nVar.f23143e == null) {
            return path;
        }
        path.reset();
        if (this.f22779c) {
            this.f22782f = true;
            return path;
        }
        Path path2 = (Path) nVar.e();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f22783g.a(path);
        this.f22782f = true;
        return path;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        if (colorFilter == y.f22109K) {
            this.f22781e.j(cVar);
        }
    }

    public final String getName() {
        return this.f22778b;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        g.g(eVar, i6, arrayList, eVar2, this);
    }
}
