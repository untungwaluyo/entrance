package s1;

import C1.a;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;

public final class m extends k {

    /* renamed from: i  reason: collision with root package name */
    public final PointF f23160i = new PointF();
    public final float[] j = new float[2];

    /* renamed from: k  reason: collision with root package name */
    public final float[] f23161k = new float[2];

    /* renamed from: l  reason: collision with root package name */
    public final PathMeasure f23162l = new PathMeasure();

    /* renamed from: m  reason: collision with root package name */
    public l f23163m;

    public m(ArrayList arrayList) {
        super(arrayList);
    }

    public final Object f(a aVar, float f9) {
        l lVar = (l) aVar;
        Path path = lVar.f23158q;
        c cVar = this.f23143e;
        if (!(cVar == null || aVar.f521h == null)) {
            float d9 = d();
            float f10 = this.f23142d;
            PointF pointF = (PointF) cVar.t(lVar.f520g, lVar.f521h.floatValue(), (PointF) lVar.f515b, (PointF) lVar.f516c, d9, f9, f10);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) aVar.f515b;
        }
        l lVar2 = this.f23163m;
        PathMeasure pathMeasure = this.f23162l;
        if (lVar2 != lVar) {
            pathMeasure.setPath(path, false);
            this.f23163m = lVar;
        }
        float length = pathMeasure.getLength();
        float f11 = f9 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.f23161k;
        pathMeasure.getPosTan(f11, fArr, fArr2);
        PointF pointF2 = this.f23160i;
        pointF2.set(fArr[0], fArr[1]);
        if (f11 < 0.0f) {
            pointF2.offset(fArr2[0] * f11, fArr2[1] * f11);
            return pointF2;
        } else if (f11 <= length) {
            return pointF2;
        } else {
            float f12 = f11 - length;
            pointF2.offset(fArr2[0] * f12, fArr2[1] * f12);
            return pointF2;
        }
    }
}
