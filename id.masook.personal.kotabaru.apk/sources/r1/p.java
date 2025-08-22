package r1;

import B1.a;
import B1.g;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import s1.C1710a;
import s1.i;
import s1.q;
import u1.C1755e;
import v1.C1783b;
import v1.C1785d;
import w1.C1817i;
import x1.b;

public final class p implements e, m, j, C1710a, k {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f22765a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    public final Path f22766b = new Path();

    /* renamed from: c  reason: collision with root package name */
    public final u f22767c;

    /* renamed from: d  reason: collision with root package name */
    public final b f22768d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22769e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f22770f;

    /* renamed from: g  reason: collision with root package name */
    public final i f22771g;

    /* renamed from: h  reason: collision with root package name */
    public final i f22772h;

    /* renamed from: i  reason: collision with root package name */
    public final q f22773i;
    public d j;

    public p(u uVar, b bVar, C1817i iVar) {
        this.f22767c = uVar;
        this.f22768d = bVar;
        this.f22769e = iVar.f23848b;
        this.f22770f = iVar.f23850d;
        i n5 = iVar.f23849c.f();
        this.f22771g = n5;
        bVar.d(n5);
        n5.a(this);
        i n9 = ((C1783b) iVar.f23851e).f();
        this.f22772h = n9;
        bVar.d(n9);
        n9.a(this);
        C1785d dVar = (C1785d) iVar.f23852f;
        dVar.getClass();
        q qVar = new q(dVar);
        this.f22773i = qVar;
        qVar.a(bVar);
        qVar.b(this);
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        this.j.a(rectF, matrix, z9);
    }

    public final void b() {
        this.f22767c.invalidateSelf();
    }

    public final void c(List list, List list2) {
        this.j.c(list, list2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0005 A[LOOP:0: B:3:0x0005->B:6:0x000f, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(java.util.ListIterator r9) {
        /*
            r8 = this;
            r1.d r0 = r8.j
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r9.previous()
            if (r0 == r8) goto L_0x0012
            goto L_0x0005
        L_0x0012:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0017:
            boolean r0 = r9.hasPrevious()
            if (r0 == 0) goto L_0x002a
            java.lang.Object r0 = r9.previous()
            r1.c r0 = (r1.c) r0
            r6.add(r0)
            r9.remove()
            goto L_0x0017
        L_0x002a:
            java.util.Collections.reverse(r6)
            r1.d r9 = new r1.d
            x1.b r3 = r8.f22768d
            java.lang.String r4 = "Repeater"
            p1.u r2 = r8.f22767c
            boolean r5 = r8.f22770f
            r7 = 0
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.j = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.p.d(java.util.ListIterator):void");
    }

    public final Path e() {
        Path e9 = this.j.e();
        Path path = this.f22766b;
        path.reset();
        float floatValue = ((Float) this.f22771g.e()).floatValue();
        float floatValue2 = ((Float) this.f22772h.e()).floatValue();
        for (int i6 = ((int) floatValue) - 1; i6 >= 0; i6--) {
            Matrix matrix = this.f22765a;
            matrix.set(this.f22773i.f(((float) i6) + floatValue2));
            path.addPath(e9, matrix);
        }
        return path;
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        if (!this.f22773i.c(colorFilter, cVar)) {
            if (colorFilter == y.f22124p) {
                this.f22771g.j(cVar);
            } else if (colorFilter == y.f22125q) {
                this.f22772h.j(cVar);
            }
        }
    }

    public final void g(Canvas canvas, Matrix matrix, int i6, a aVar) {
        float floatValue = ((Float) this.f22771g.e()).floatValue();
        float floatValue2 = ((Float) this.f22772h.e()).floatValue();
        q qVar = this.f22773i;
        float floatValue3 = ((Float) qVar.f23187m.e()).floatValue() / 100.0f;
        float floatValue4 = ((Float) qVar.f23188n.e()).floatValue() / 100.0f;
        for (int i9 = ((int) floatValue) - 1; i9 >= 0; i9--) {
            Matrix matrix2 = this.f22765a;
            matrix2.set(matrix);
            float f9 = (float) i9;
            matrix2.preConcat(qVar.f(f9 + floatValue2));
            this.j.g(canvas, matrix2, (int) (g.f(floatValue3, floatValue4, f9 / floatValue) * ((float) i6)), aVar);
        }
    }

    public final String getName() {
        return this.f22769e;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        g.g(eVar, i6, arrayList, eVar2, this);
        for (int i9 = 0; i9 < this.j.f22682i.size(); i9++) {
            c cVar = (c) this.j.f22682i.get(i9);
            if (cVar instanceof k) {
                g.g(eVar, i6, arrayList, eVar2, (k) cVar);
            }
        }
    }
}
