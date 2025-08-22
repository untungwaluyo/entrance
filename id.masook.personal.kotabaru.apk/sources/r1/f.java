package r1;

import B1.g;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.PointF;
import h1.n;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import s1.C1710a;
import s1.e;
import s1.j;
import u1.C1755e;
import w1.C1809a;
import x1.b;

public final class f implements m, C1710a, k {

    /* renamed from: a  reason: collision with root package name */
    public final Path f22685a = new Path();

    /* renamed from: b  reason: collision with root package name */
    public final String f22686b;

    /* renamed from: c  reason: collision with root package name */
    public final u f22687c;

    /* renamed from: d  reason: collision with root package name */
    public final j f22688d;

    /* renamed from: e  reason: collision with root package name */
    public final e f22689e;

    /* renamed from: f  reason: collision with root package name */
    public final C1809a f22690f;

    /* renamed from: g  reason: collision with root package name */
    public final n f22691g = new n();

    /* renamed from: h  reason: collision with root package name */
    public boolean f22692h;

    public f(u uVar, b bVar, C1809a aVar) {
        this.f22686b = aVar.f23804a;
        this.f22687c = uVar;
        e f9 = aVar.f23806c.f();
        this.f22688d = (j) f9;
        e f10 = aVar.f23805b.f();
        this.f22689e = f10;
        this.f22690f = aVar;
        bVar.d(f9);
        bVar.d(f10);
        f9.a(this);
        f10.a(this);
    }

    public final void b() {
        this.f22692h = false;
        this.f22687c.invalidateSelf();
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
                        this.f22691g.f16896a.add(tVar);
                        tVar.d(this);
                    }
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final Path e() {
        boolean z9 = this.f22692h;
        Path path = this.f22685a;
        if (z9) {
            return path;
        }
        path.reset();
        C1809a aVar = this.f22690f;
        if (aVar.f23808e) {
            this.f22692h = true;
            return path;
        }
        PointF pointF = (PointF) this.f22688d.e();
        float f9 = pointF.x / 2.0f;
        float f10 = pointF.y / 2.0f;
        float f11 = f9 * 0.55228f;
        float f12 = f10 * 0.55228f;
        path.reset();
        if (aVar.f23807d) {
            float f13 = -f10;
            path.moveTo(0.0f, f13);
            float f14 = 0.0f - f11;
            float f15 = -f9;
            float f16 = 0.0f - f12;
            Path path2 = path;
            path2.cubicTo(f14, f13, f15, f16, f15, 0.0f);
            float f17 = f12 + 0.0f;
            path2.cubicTo(f15, f17, f14, f10, 0.0f, f10);
            float f18 = f11 + 0.0f;
            path2.cubicTo(f18, f10, f9, f17, f9, 0.0f);
            path2.cubicTo(f9, f16, f18, f13, 0.0f, f13);
        } else {
            float f19 = -f10;
            path.moveTo(0.0f, f19);
            float f20 = f11 + 0.0f;
            float f21 = 0.0f - f12;
            Path path3 = path;
            path3.cubicTo(f20, f19, f9, f21, f9, 0.0f);
            float f22 = f12 + 0.0f;
            path3.cubicTo(f9, f22, f20, f10, 0.0f, f10);
            float f23 = 0.0f - f11;
            float f24 = -f9;
            path3.cubicTo(f23, f10, f24, f22, f24, 0.0f);
            path3.cubicTo(f24, f21, f23, f19, 0.0f, f19);
        }
        PointF pointF2 = (PointF) this.f22689e.e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f22691g.a(path);
        this.f22692h = true;
        return path;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        if (colorFilter == y.f22115f) {
            this.f22688d.j(cVar);
        } else if (colorFilter == y.f22118i) {
            this.f22689e.j(cVar);
        }
    }

    public final String getName() {
        return this.f22686b;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        g.g(eVar, i6, arrayList, eVar2, this);
    }
}
