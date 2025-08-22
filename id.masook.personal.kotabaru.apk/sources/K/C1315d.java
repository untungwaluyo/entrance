package k;

import android.animation.TimeInterpolator;

/* renamed from: k.d  reason: case insensitive filesystem */
public final class C1315d implements TimeInterpolator {

    /* renamed from: a  reason: collision with root package name */
    public int[] f19831a;

    /* renamed from: b  reason: collision with root package name */
    public int f19832b;

    /* renamed from: c  reason: collision with root package name */
    public int f19833c;

    public final float getInterpolation(float f9) {
        float f10;
        int i6 = (int) ((f9 * ((float) this.f19833c)) + 0.5f);
        int i9 = this.f19832b;
        int[] iArr = this.f19831a;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = iArr[i10];
            if (i6 < i11) {
                break;
            }
            i6 -= i11;
            i10++;
        }
        if (i10 < i9) {
            f10 = ((float) i6) / ((float) this.f19833c);
        } else {
            f10 = 0.0f;
        }
        return (((float) i10) / ((float) i9)) + f10;
    }
}
