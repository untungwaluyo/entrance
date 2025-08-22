package androidx.vectordrawable.graphics.drawable;

import E4.b;
import android.graphics.Paint;

public final class i extends l {

    /* renamed from: d  reason: collision with root package name */
    public b f7840d;

    /* renamed from: e  reason: collision with root package name */
    public float f7841e;

    /* renamed from: f  reason: collision with root package name */
    public b f7842f;

    /* renamed from: g  reason: collision with root package name */
    public float f7843g;

    /* renamed from: h  reason: collision with root package name */
    public float f7844h;

    /* renamed from: i  reason: collision with root package name */
    public float f7845i;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public float f7846k;

    /* renamed from: l  reason: collision with root package name */
    public Paint.Cap f7847l;

    /* renamed from: m  reason: collision with root package name */
    public Paint.Join f7848m;

    /* renamed from: n  reason: collision with root package name */
    public float f7849n;

    public final boolean a() {
        if (this.f7842f.d() || this.f7840d.d()) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(int[] r7) {
        /*
            r6 = this;
            E4.b r0 = r6.f7842f
            boolean r1 = r0.d()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = r0.f1011d
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f1009b
            if (r1 == r4) goto L_0x001e
            r0.f1009b = r1
            r0 = 1
            goto L_0x001f
        L_0x001e:
            r0 = 0
        L_0x001f:
            E4.b r1 = r6.f7840d
            boolean r4 = r1.d()
            if (r4 == 0) goto L_0x003a
            java.lang.Object r4 = r1.f1011d
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f1009b
            if (r7 == r4) goto L_0x003a
            r1.f1009b = r7
            r2 = 1
        L_0x003a:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.i.b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.f7844h;
    }

    public int getFillColor() {
        return this.f7842f.f1009b;
    }

    public float getStrokeAlpha() {
        return this.f7843g;
    }

    public int getStrokeColor() {
        return this.f7840d.f1009b;
    }

    public float getStrokeWidth() {
        return this.f7841e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.f7846k;
    }

    public float getTrimPathStart() {
        return this.f7845i;
    }

    public void setFillAlpha(float f9) {
        this.f7844h = f9;
    }

    public void setFillColor(int i6) {
        this.f7842f.f1009b = i6;
    }

    public void setStrokeAlpha(float f9) {
        this.f7843g = f9;
    }

    public void setStrokeColor(int i6) {
        this.f7840d.f1009b = i6;
    }

    public void setStrokeWidth(float f9) {
        this.f7841e = f9;
    }

    public void setTrimPathEnd(float f9) {
        this.j = f9;
    }

    public void setTrimPathOffset(float f9) {
        this.f7846k = f9;
    }

    public void setTrimPathStart(float f9) {
        this.f7845i = f9;
    }
}
