package l3;

import C1.b;
import F3.e;

public final class h extends e implements Cloneable {

    /* renamed from: k  reason: collision with root package name */
    public float f20433k;

    /* renamed from: l  reason: collision with root package name */
    public float f20434l;

    /* renamed from: m  reason: collision with root package name */
    public float f20435m;

    /* renamed from: n  reason: collision with root package name */
    public float f20436n;

    /* renamed from: o  reason: collision with root package name */
    public float f20437o;

    /* renamed from: p  reason: collision with root package name */
    public float f20438p;

    public final void o(float f9, float f10, float f11, b bVar) {
        boolean z9;
        float f12;
        float f13;
        float f14 = f9;
        float f15 = f11;
        b bVar2 = bVar;
        float f16 = this.f20435m;
        if (f16 == 0.0f) {
            bVar2.d(f14, 0.0f);
            return;
        }
        float f17 = ((this.f20434l * 2.0f) + f16) / 2.0f;
        float f18 = f15 * this.f20433k;
        float f19 = f10 + this.f20437o;
        float g5 = android.support.v4.media.session.h.g(1.0f, f15, f17, this.f20436n * f15);
        if (g5 / f17 >= 1.0f) {
            bVar2.d(f14, 0.0f);
            return;
        }
        float f20 = this.f20438p;
        float f21 = f20 * f15;
        if (f20 == -1.0f || Math.abs((f20 * 2.0f) - f16) < 0.1f) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            f13 = 1.75f;
            f12 = 0.0f;
        } else {
            f12 = g5;
            f13 = 0.0f;
        }
        float f22 = f17 + f18;
        float f23 = f12 + f18;
        float sqrt = (float) Math.sqrt((double) ((f22 * f22) - (f23 * f23)));
        float f24 = f19 - sqrt;
        float f25 = f19 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan((double) (sqrt / f23)));
        float f26 = (90.0f - degrees) + f13;
        bVar2.d(f24, 0.0f);
        float f27 = f18 * 2.0f;
        float f28 = degrees;
        bVar.a(f24 - f18, 0.0f, f24 + f18, f27, 270.0f, degrees);
        if (z9) {
            bVar.a(f19 - f17, (-f17) - f12, f19 + f17, f17 - f12, 180.0f - f26, (f26 * 2.0f) - 180.0f);
        } else {
            float f29 = this.f20434l;
            float f30 = f21 * 2.0f;
            float f31 = f19 - f17;
            bVar.a(f31, -(f21 + f29), f31 + f29 + f30, f29 + f21, 180.0f - f26, ((f26 * 2.0f) - 180.0f) / 2.0f);
            float f32 = f19 + f17;
            float f33 = this.f20434l;
            bVar2.d(f32 - ((f33 / 2.0f) + f21), f33 + f21);
            float f34 = this.f20434l;
            bVar.a(f32 - (f30 + f34), -(f21 + f34), f32, f34 + f21, 90.0f, f26 - 0.049804688f);
        }
        bVar.a(f25 - f18, 0.0f, f25 + f18, f27, 270.0f - f28, f28);
        bVar2.d(f14, 0.0f);
    }

    public final void t(float f9) {
        if (f9 >= 0.0f) {
            this.f20436n = f9;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }
}
