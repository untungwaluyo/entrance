package x1;

import B1.j;
import B1.k;
import D8.a;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1.u;
import p1.y;
import s1.e;
import s1.h;
import s1.i;
import s1.r;
import u.g;
import u1.C1755e;
import v1.C1783b;

public final class c extends b {

    /* renamed from: D  reason: collision with root package name */
    public e f23987D;

    /* renamed from: E  reason: collision with root package name */
    public final ArrayList f23988E = new ArrayList();

    /* renamed from: F  reason: collision with root package name */
    public final RectF f23989F = new RectF();

    /* renamed from: G  reason: collision with root package name */
    public final RectF f23990G = new RectF();

    /* renamed from: H  reason: collision with root package name */
    public final RectF f23991H = new RectF();

    /* renamed from: I  reason: collision with root package name */
    public final k f23992I = new k();

    /* renamed from: J  reason: collision with root package name */
    public final j f23993J = new j(0, false);

    /* renamed from: K  reason: collision with root package name */
    public float f23994K;

    /* renamed from: L  reason: collision with root package name */
    public boolean f23995L = true;

    /* renamed from: M  reason: collision with root package name */
    public final h f23996M;

    public c(u uVar, e eVar, List list, p1.h hVar) {
        super(uVar, eVar);
        b bVar;
        b bVar2;
        String str;
        C1783b bVar3 = eVar.f24024s;
        if (bVar3 != null) {
            i n5 = bVar3.f();
            this.f23987D = n5;
            d(n5);
            this.f23987D.a(this);
        } else {
            this.f23987D = null;
        }
        g gVar = new g(hVar.j.size());
        int size = list.size() - 1;
        b bVar4 = null;
        while (true) {
            if (size >= 0) {
                e eVar2 = (e) list.get(size);
                int d9 = z.e.d(eVar2.f24011e);
                if (d9 == 0) {
                    bVar2 = new c(uVar, eVar2, (List) hVar.f21999c.get(eVar2.f24013g), hVar);
                } else if (d9 == 1) {
                    bVar2 = new h(uVar, eVar2);
                } else if (d9 == 2) {
                    bVar2 = new d(uVar, eVar2);
                } else if (d9 == 3) {
                    bVar2 = new b(uVar, eVar2);
                } else if (d9 == 4) {
                    bVar2 = new g(uVar, eVar2, this, hVar);
                } else if (d9 != 5) {
                    switch (eVar2.f24011e) {
                        case 1:
                            str = "PRE_COMP";
                            break;
                        case 2:
                            str = "SOLID";
                            break;
                        case 3:
                            str = "IMAGE";
                            break;
                        case 4:
                            str = "NULL";
                            break;
                        case 5:
                            str = "SHAPE";
                            break;
                        case 6:
                            str = "TEXT";
                            break;
                        case 7:
                            str = "UNKNOWN";
                            break;
                        default:
                            str = "null";
                            break;
                    }
                    B1.c.b("Unknown layer type ".concat(str));
                    bVar2 = null;
                } else {
                    bVar2 = new j(uVar, eVar2);
                }
                if (bVar2 != null) {
                    gVar.h(bVar2.f23977p.f24010d, bVar2);
                    if (bVar4 != null) {
                        bVar4.f23980s = bVar2;
                        bVar4 = null;
                    } else {
                        this.f23988E.add(0, bVar2);
                        int d10 = z.e.d(eVar2.f24026u);
                        if (d10 == 1 || d10 == 2) {
                            bVar4 = bVar2;
                        }
                    }
                }
                size--;
            } else {
                for (int i6 = 0; i6 < gVar.i(); i6++) {
                    b bVar5 = (b) gVar.d(gVar.g(i6));
                    if (!(bVar5 == null || (bVar = (b) gVar.d(bVar5.f23977p.f24012f)) == null)) {
                        bVar5.f23981t = bVar;
                    }
                }
                a aVar = this.f23977p.x;
                if (aVar != null) {
                    this.f23996M = new h(this, this, aVar);
                    return;
                }
                return;
            }
        }
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        super.a(rectF, matrix, z9);
        ArrayList arrayList = this.f23988E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f23989F;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) arrayList.get(size)).a(rectF2, this.f23975n, true);
            rectF.union(rectF2);
        }
    }

    public final void f(ColorFilter colorFilter, io.sentry.internal.debugmeta.c cVar) {
        super.f(colorFilter, cVar);
        if (colorFilter == y.f22133z) {
            r rVar = new r(cVar, (Object) null);
            this.f23987D = rVar;
            rVar.a(this);
            d(this.f23987D);
            return;
        }
        h hVar = this.f23996M;
        if (colorFilter == 5 && hVar != null) {
            hVar.f23151c.j(cVar);
        } else if (colorFilter == y.f22100B && hVar != null) {
            hVar.c(cVar);
        } else if (colorFilter == y.f22101C && hVar != null) {
            hVar.f23153e.j(cVar);
        } else if (colorFilter == y.f22102D && hVar != null) {
            hVar.f23154f.j(cVar);
        } else if (colorFilter == y.f22103E && hVar != null) {
            hVar.f23155g.j(cVar);
        }
    }

    public final void k(Canvas canvas, Matrix matrix, int i6, B1.a aVar) {
        boolean z9;
        Canvas canvas2;
        h hVar = this.f23996M;
        boolean z10 = false;
        if (aVar == null && hVar == null) {
            z9 = false;
        } else {
            z9 = true;
        }
        u uVar = this.f23976o;
        boolean z11 = uVar.f22084s;
        ArrayList arrayList = this.f23988E;
        int i9 = 255;
        if ((z11 && arrayList.size() > 1 && i6 != 255) || (z9 && uVar.f22085t)) {
            z10 = true;
        }
        if (!z10) {
            i9 = i6;
        }
        if (hVar != null) {
            aVar = hVar.a(matrix, i9);
        }
        boolean z12 = this.f23995L;
        RectF rectF = this.f23990G;
        e eVar = this.f23977p;
        if (z12 || !"__container".equals(eVar.f24009c)) {
            rectF.set(0.0f, 0.0f, eVar.f24020o, eVar.f24021p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                RectF rectF2 = this.f23991H;
                ((b) it.next()).a(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        k kVar = this.f23992I;
        if (z10) {
            j jVar = this.f23993J;
            jVar.f360b = null;
            jVar.f359a = i6;
            if (aVar != null) {
                if (Color.alpha(aVar.f336d) > 0) {
                    jVar.f360b = aVar;
                } else {
                    jVar.f360b = null;
                }
                aVar = null;
            }
            canvas2 = kVar.e(canvas, rectF, jVar);
        } else {
            canvas2 = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).g(canvas2, matrix, i9, aVar);
            }
        }
        if (z10) {
            kVar.c();
        }
        canvas.restore();
    }

    public final void p(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = this.f23988E;
            if (i9 < arrayList2.size()) {
                ((b) arrayList2.get(i9)).h(eVar, i6, arrayList, eVar2);
                i9++;
            } else {
                return;
            }
        }
    }

    public final void q(boolean z9) {
        super.q(z9);
        Iterator it = this.f23988E.iterator();
        while (it.hasNext()) {
            ((b) it.next()).q(z9);
        }
    }

    public final void r(float f9) {
        this.f23994K = f9;
        super.r(f9);
        e eVar = this.f23987D;
        e eVar2 = this.f23977p;
        if (eVar != null) {
            p1.h hVar = this.f23976o.f22067a;
            f9 = ((((Float) eVar.e()).floatValue() * eVar2.f24008b.f22009n) - eVar2.f24008b.f22007l) / ((hVar.f22008m - hVar.f22007l) + 0.01f);
        }
        if (this.f23987D == null) {
            p1.h hVar2 = eVar2.f24008b;
            f9 -= eVar2.f24019n / (hVar2.f22008m - hVar2.f22007l);
        }
        if (eVar2.f24018m != 0.0f && !"__container".equals(eVar2.f24009c)) {
            f9 /= eVar2.f24018m;
        }
        ArrayList arrayList = this.f23988E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).r(f9);
        }
    }
}
