package u1;

import android.graphics.PointF;

/* renamed from: u1.a  reason: case insensitive filesystem */
public final class C1751a {

    /* renamed from: a  reason: collision with root package name */
    public final PointF f23417a;

    /* renamed from: b  reason: collision with root package name */
    public final PointF f23418b;

    /* renamed from: c  reason: collision with root package name */
    public final PointF f23419c;

    public C1751a() {
        this.f23417a = new PointF();
        this.f23418b = new PointF();
        this.f23419c = new PointF();
    }

    public final String toString() {
        PointF pointF = this.f23419c;
        Float valueOf = Float.valueOf(pointF.x);
        Float valueOf2 = Float.valueOf(pointF.y);
        PointF pointF2 = this.f23417a;
        Float valueOf3 = Float.valueOf(pointF2.x);
        Float valueOf4 = Float.valueOf(pointF2.y);
        PointF pointF3 = this.f23418b;
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{valueOf, valueOf2, valueOf3, valueOf4, Float.valueOf(pointF3.x), Float.valueOf(pointF3.y)});
    }

    public C1751a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f23417a = pointF;
        this.f23418b = pointF2;
        this.f23419c = pointF3;
    }
}
