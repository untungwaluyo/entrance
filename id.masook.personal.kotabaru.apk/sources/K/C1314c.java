package k;

import B8.g;
import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* renamed from: k.c  reason: case insensitive filesystem */
public final class C1314c extends g {

    /* renamed from: e  reason: collision with root package name */
    public final ObjectAnimator f19829e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f19830f;

    /* JADX WARNING: type inference failed for: r4v0, types: [k.d, android.animation.TimeInterpolator, java.lang.Object] */
    public C1314c(AnimationDrawable animationDrawable, boolean z9, boolean z10) {
        int i6;
        int i9;
        int i10;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        if (z9) {
            i6 = numberOfFrames - 1;
        } else {
            i6 = 0;
        }
        if (z9) {
            i9 = 0;
        } else {
            i9 = numberOfFrames - 1;
        }
        ? obj = new Object();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        obj.f19832b = numberOfFrames2;
        int[] iArr = obj.f19831a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            obj.f19831a = new int[numberOfFrames2];
        }
        int[] iArr2 = obj.f19831a;
        int i11 = 0;
        for (int i12 = 0; i12 < numberOfFrames2; i12++) {
            if (z9) {
                i10 = (numberOfFrames2 - i12) - 1;
            } else {
                i10 = i12;
            }
            int duration = animationDrawable.getDuration(i10);
            iArr2[i12] = duration;
            i11 += duration;
        }
        obj.f19833c = i11;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", new int[]{i6, i9});
        ofInt.setAutoCancel(true);
        ofInt.setDuration((long) obj.f19833c);
        ofInt.setInterpolator(obj);
        this.f19830f = z10;
        this.f19829e = ofInt;
    }

    public final boolean c() {
        return this.f19830f;
    }

    public final void r() {
        this.f19829e.reverse();
    }

    public final void v() {
        this.f19829e.start();
    }

    public final void w() {
        this.f19829e.cancel();
    }
}
