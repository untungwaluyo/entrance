package x1;

import D8.a;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import h0.C1015a;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.Collections;
import p1.u;
import p1.y;
import r1.d;
import s1.h;
import u1.C1755e;
import w1.C1821m;

public final class g extends b {

    /* renamed from: D  reason: collision with root package name */
    public final d f24030D;

    /* renamed from: E  reason: collision with root package name */
    public final c f24031E;

    /* renamed from: F  reason: collision with root package name */
    public final h f24032F;

    public g(u uVar, e eVar, c cVar, p1.h hVar) {
        super(uVar, eVar);
        this.f24031E = cVar;
        d dVar = new d(uVar, this, new C1821m("__container", eVar.f24007a, false), hVar);
        this.f24030D = dVar;
        dVar.c(Collections.emptyList(), Collections.emptyList());
        a aVar = this.f23977p.x;
        if (aVar != null) {
            this.f24032F = new h(this, this, aVar);
        }
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        super.a(rectF, matrix, z9);
        this.f24030D.a(rectF, this.f23975n, z9);
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        super.f(colorFilter, cVar);
        PointF pointF = y.f22110a;
        h hVar = this.f24032F;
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
        h hVar = this.f24032F;
        if (hVar != null) {
            aVar = hVar.a(matrix, i6);
        }
        this.f24030D.g(canvas, matrix, i6, aVar);
    }

    public final C1015a l() {
        C1015a aVar = this.f23977p.f24028w;
        if (aVar != null) {
            return aVar;
        }
        return this.f24031E.f23977p.f24028w;
    }

    public final void p(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        this.f24030D.h(eVar, i6, arrayList, eVar2);
    }
}
