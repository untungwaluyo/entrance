package s1;

import B1.g;
import C1.a;
import C1.c;
import O3.b;
import android.graphics.PointF;
import android.support.v4.media.session.h;
import java.util.List;
import w1.C1811c;

public final class j extends k {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f23157i;
    public final Object j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(int i6, List list) {
        super(list);
        this.f23157i = i6;
        switch (i6) {
            case 1:
                super(list);
                this.j = new PointF();
                return;
            case 2:
                super(list);
                this.j = new c();
                return;
            default:
                int i9 = 0;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    C1811c cVar = (C1811c) ((a) list.get(i10)).f515b;
                    if (cVar != null) {
                        i9 = Math.max(i9, cVar.f23810b.length);
                    }
                }
                this.j = new C1811c(new float[i9], new int[i9]);
                return;
        }
    }

    public final Object f(a aVar, float f9) {
        Object obj;
        switch (this.f23157i) {
            case 0:
                C1811c cVar = (C1811c) aVar.f515b;
                C1811c cVar2 = (C1811c) aVar.f516c;
                C1811c cVar3 = (C1811c) this.j;
                cVar3.getClass();
                if (cVar.equals(cVar2)) {
                    cVar3.a(cVar);
                } else if (f9 <= 0.0f) {
                    cVar3.a(cVar);
                } else if (f9 >= 1.0f) {
                    cVar3.a(cVar2);
                } else {
                    int[] iArr = cVar.f23810b;
                    int length = iArr.length;
                    int[] iArr2 = cVar2.f23810b;
                    if (length == iArr2.length) {
                        int i6 = 0;
                        while (true) {
                            int length2 = iArr.length;
                            int[] iArr3 = cVar3.f23810b;
                            float[] fArr = cVar3.f23809a;
                            if (i6 < length2) {
                                fArr[i6] = g.f(cVar.f23809a[i6], cVar2.f23809a[i6], f9);
                                iArr3[i6] = b.k(f9, iArr[i6], iArr2[i6]);
                                i6++;
                            } else {
                                for (int length3 = iArr.length; length3 < fArr.length; length3++) {
                                    fArr[length3] = fArr[iArr.length - 1];
                                    iArr3[length3] = iArr3[iArr.length - 1];
                                }
                            }
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr.length);
                        sb.append(" vs ");
                        throw new IllegalArgumentException(A1.c.l(sb, iArr2.length, ")"));
                    }
                }
                return cVar3;
            case 1:
                return l(aVar, f9, f9, f9);
            default:
                Object obj2 = aVar.f515b;
                if (obj2 == null || (obj = aVar.f516c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                c cVar4 = (c) obj2;
                c cVar5 = (c) obj;
                io.sentry.internal.debugmeta.c cVar6 = this.f23143e;
                if (cVar6 != null) {
                    c cVar7 = (c) cVar6.t(aVar.f520g, aVar.f521h.floatValue(), cVar4, cVar5, f9, d(), this.f23142d);
                    if (cVar7 != null) {
                        return cVar7;
                    }
                }
                float f10 = g.f(cVar4.f536a, cVar5.f536a, f9);
                float f11 = g.f(cVar4.f537b, cVar5.f537b, f9);
                c cVar8 = (c) this.j;
                cVar8.f536a = f10;
                cVar8.f537b = f11;
                return cVar8;
        }
    }

    public /* bridge */ /* synthetic */ Object g(a aVar, float f9, float f10, float f11) {
        switch (this.f23157i) {
            case 1:
                return l(aVar, f9, f10, f11);
            default:
                return super.g(aVar, f9, f10, f11);
        }
    }

    public PointF l(a aVar, float f9, float f10, float f11) {
        Object obj;
        Object obj2 = aVar.f515b;
        if (obj2 == null || (obj = aVar.f516c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF = (PointF) obj2;
        PointF pointF2 = (PointF) obj;
        io.sentry.internal.debugmeta.c cVar = this.f23143e;
        if (cVar != null) {
            PointF pointF3 = (PointF) cVar.t(aVar.f520g, aVar.f521h.floatValue(), pointF, pointF2, f9, d(), this.f23142d);
            if (pointF3 != null) {
                return pointF3;
            }
        }
        PointF pointF4 = (PointF) this.j;
        float f12 = pointF.x;
        float g5 = h.g(pointF2.x, f12, f10, f12);
        float f13 = pointF.y;
        pointF4.set(g5, h.g(pointF2.y, f13, f11, f13));
        return pointF4;
    }
}
