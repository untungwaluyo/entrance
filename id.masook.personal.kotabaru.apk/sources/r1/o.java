package r1;

import B1.g;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import h1.n;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import s1.C1710a;
import s1.e;
import s1.i;
import u1.C1755e;
import v1.C1782a;
import w1.C1817i;
import x1.b;

public final class o implements C1710a, k, m {

    /* renamed from: a  reason: collision with root package name */
    public final Path f22755a = new Path();

    /* renamed from: b  reason: collision with root package name */
    public final RectF f22756b = new RectF();

    /* renamed from: c  reason: collision with root package name */
    public final String f22757c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22758d;

    /* renamed from: e  reason: collision with root package name */
    public final u f22759e;

    /* renamed from: f  reason: collision with root package name */
    public final e f22760f;

    /* renamed from: g  reason: collision with root package name */
    public final e f22761g;

    /* renamed from: h  reason: collision with root package name */
    public final i f22762h;

    /* renamed from: i  reason: collision with root package name */
    public final n f22763i = new n();
    public e j = null;

    /* renamed from: k  reason: collision with root package name */
    public boolean f22764k;

    public o(u uVar, b bVar, C1817i iVar) {
        this.f22757c = iVar.f23848b;
        this.f22758d = iVar.f23850d;
        this.f22759e = uVar;
        e f9 = iVar.f23851e.f();
        this.f22760f = f9;
        e f10 = ((C1782a) iVar.f23852f).f();
        this.f22761g = f10;
        i n5 = iVar.f23849c.f();
        this.f22762h = n5;
        bVar.d(f9);
        bVar.d(f10);
        bVar.d(n5);
        f9.a(this);
        f10.a(this);
        n5.a(this);
    }

    public final void b() {
        this.f22764k = false;
        this.f22759e.invalidateSelf();
    }

    public final void c(List list, List list2) {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i6 < arrayList.size()) {
                c cVar = (c) arrayList.get(i6);
                if (cVar instanceof t) {
                    t tVar = (t) cVar;
                    if (tVar.f22791c == 1) {
                        this.f22763i.f16896a.add(tVar);
                        tVar.d(this);
                        i6++;
                    }
                }
                if (cVar instanceof q) {
                    this.j = ((q) cVar).f22775b;
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final Path e() {
        float f9;
        e eVar;
        boolean z9 = this.f22764k;
        Path path = this.f22755a;
        if (z9) {
            return path;
        }
        path.reset();
        if (this.f22758d) {
            this.f22764k = true;
            return path;
        }
        PointF pointF = (PointF) this.f22761g.e();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        i iVar = this.f22762h;
        if (iVar == null) {
            f9 = 0.0f;
        } else {
            f9 = iVar.l();
        }
        if (f9 == 0.0f && (eVar = this.j) != null) {
            f9 = Math.min(((Float) eVar.e()).floatValue(), Math.min(f10, f11));
        }
        float min = Math.min(f10, f11);
        if (f9 > min) {
            f9 = min;
        }
        PointF pointF2 = (PointF) this.f22760f.e();
        path.moveTo(pointF2.x + f10, (pointF2.y - f11) + f9);
        path.lineTo(pointF2.x + f10, (pointF2.y + f11) - f9);
        RectF rectF = this.f22756b;
        int i6 = (f9 > 0.0f ? 1 : (f9 == 0.0f ? 0 : -1));
        if (i6 > 0) {
            float f12 = pointF2.x + f10;
            float f13 = f9 * 2.0f;
            float f14 = pointF2.y + f11;
            rectF.set(f12 - f13, f14 - f13, f12, f14);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x - f10) + f9, pointF2.y + f11);
        if (i6 > 0) {
            float f15 = pointF2.x - f10;
            float f16 = pointF2.y + f11;
            float f17 = f9 * 2.0f;
            rectF.set(f15, f16 - f17, f17 + f15, f16);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f10, (pointF2.y - f11) + f9);
        if (i6 > 0) {
            float f18 = pointF2.x - f10;
            float f19 = pointF2.y - f11;
            float f20 = f9 * 2.0f;
            rectF.set(f18, f19, f18 + f20, f20 + f19);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f10) - f9, pointF2.y - f11);
        if (i6 > 0) {
            float f21 = pointF2.x + f10;
            float f22 = f9 * 2.0f;
            float f23 = pointF2.y - f11;
            rectF.set(f21 - f22, f23, f21, f22 + f23);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f22763i.a(path);
        this.f22764k = true;
        return path;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        if (colorFilter == y.f22116g) {
            this.f22761g.j(cVar);
        } else if (colorFilter == y.f22118i) {
            this.f22760f.j(cVar);
        } else if (colorFilter == y.f22117h) {
            this.f22762h.j(cVar);
        }
    }

    public final String getName() {
        return this.f22757c;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        g.g(eVar, i6, arrayList, eVar2, this);
    }
}
