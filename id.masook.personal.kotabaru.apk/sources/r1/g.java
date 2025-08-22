package r1;

import B1.a;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.List;
import p1.u;
import p1.y;
import q1.C1603a;
import s1.C1710a;
import s1.e;
import s1.f;
import s1.i;
import s1.r;
import u1.C1755e;
import v1.C1782a;
import v1.C1783b;
import w1.C1820l;
import x1.b;

public final class g implements e, C1710a, k {

    /* renamed from: a  reason: collision with root package name */
    public final Path f22693a;

    /* renamed from: b  reason: collision with root package name */
    public final C1603a f22694b = new C1603a(1, 0);

    /* renamed from: c  reason: collision with root package name */
    public final b f22695c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22696d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22697e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f22698f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public final f f22699g;

    /* renamed from: h  reason: collision with root package name */
    public final f f22700h;

    /* renamed from: i  reason: collision with root package name */
    public r f22701i;
    public final u j;

    /* renamed from: k  reason: collision with root package name */
    public e f22702k;

    /* renamed from: l  reason: collision with root package name */
    public float f22703l;

    public g(u uVar, b bVar, C1820l lVar) {
        Path path = new Path();
        this.f22693a = path;
        this.f22695c = bVar;
        this.f22696d = lVar.f23859c;
        this.f22697e = lVar.f23862f;
        this.j = uVar;
        if (bVar.l() != null) {
            i n5 = ((C1783b) bVar.l().f16829a).f();
            this.f22702k = n5;
            n5.a(this);
            bVar.d(this.f22702k);
        }
        C1782a aVar = lVar.f23860d;
        if (aVar != null) {
            C1782a aVar2 = lVar.f23861e;
            path.setFillType(lVar.f23858b);
            e f9 = aVar.f();
            this.f22699g = (f) f9;
            f9.a(this);
            bVar.d(f9);
            e f10 = aVar2.f();
            this.f22700h = (f) f10;
            f10.a(this);
            bVar.d(f10);
            return;
        }
        this.f22699g = null;
        this.f22700h = null;
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        Path path = this.f22693a;
        path.reset();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f22698f;
            if (i6 < arrayList.size()) {
                path.addPath(((m) arrayList.get(i6)).e(), matrix);
                i6++;
            } else {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
        }
    }

    public final void b() {
        this.j.invalidateSelf();
    }

    public final void c(List list, List list2) {
        for (int i6 = 0; i6 < list2.size(); i6++) {
            c cVar = (c) list2.get(i6);
            if (cVar instanceof m) {
                this.f22698f.add((m) cVar);
            }
        }
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        PointF pointF = y.f22110a;
        if (colorFilter == 1) {
            this.f22699g.j(cVar);
        } else if (colorFilter == 4) {
            this.f22700h.j(cVar);
        } else {
            ColorFilter colorFilter2 = y.f22104F;
            b bVar = this.f22695c;
            if (colorFilter == colorFilter2) {
                r rVar = this.f22701i;
                if (rVar != null) {
                    bVar.o(rVar);
                }
                r rVar2 = new r(cVar, (Object) null);
                this.f22701i = rVar2;
                rVar2.a(this);
                bVar.d(this.f22701i);
            } else if (colorFilter == y.f22114e) {
                e eVar = this.f22702k;
                if (eVar != null) {
                    eVar.j(cVar);
                    return;
                }
                r rVar3 = new r(cVar, (Object) null);
                this.f22702k = rVar3;
                rVar3.a(this);
                bVar.d(this.f22702k);
            }
        }
    }

    public final void g(Canvas canvas, Matrix matrix, int i6, a aVar) {
        BlurMaskFilter blurMaskFilter;
        if (!this.f22697e) {
            f fVar = this.f22699g;
            int l5 = fVar.l(fVar.f23141c.e(), fVar.c());
            float intValue = ((float) ((Integer) this.f22700h.e()).intValue()) / 100.0f;
            int c9 = (B1.g.c((int) (((float) i6) * intValue)) << 24) | (l5 & 16777215);
            C1603a aVar2 = this.f22694b;
            aVar2.setColor(c9);
            r rVar = this.f22701i;
            if (rVar != null) {
                aVar2.setColorFilter((ColorFilter) rVar.e());
            }
            e eVar = this.f22702k;
            if (eVar != null) {
                float floatValue = ((Float) eVar.e()).floatValue();
                if (floatValue == 0.0f) {
                    aVar2.setMaskFilter((MaskFilter) null);
                } else if (floatValue != this.f22703l) {
                    b bVar = this.f22695c;
                    if (bVar.f23960A == floatValue) {
                        blurMaskFilter = bVar.f23961B;
                    } else {
                        BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                        bVar.f23961B = blurMaskFilter2;
                        bVar.f23960A = floatValue;
                        blurMaskFilter = blurMaskFilter2;
                    }
                    aVar2.setMaskFilter(blurMaskFilter);
                }
                this.f22703l = floatValue;
            }
            if (aVar != null) {
                aVar.a((int) (intValue * 255.0f), aVar2);
            } else {
                aVar2.clearShadowLayer();
            }
            Path path = this.f22693a;
            path.reset();
            int i9 = 0;
            while (true) {
                ArrayList arrayList = this.f22698f;
                if (i9 < arrayList.size()) {
                    path.addPath(((m) arrayList.get(i9)).e(), matrix);
                    i9++;
                } else {
                    canvas.drawPath(path, aVar2);
                    return;
                }
            }
        }
    }

    public final String getName() {
        return this.f22696d;
    }

    public final void h(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2) {
        B1.g.g(eVar, i6, arrayList, eVar2, this);
    }
}
