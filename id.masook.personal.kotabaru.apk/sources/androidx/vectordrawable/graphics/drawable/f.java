package androidx.vectordrawable.graphics.drawable;

import android.animation.TypeEvaluator;
import android.support.v4.media.session.h;

public final class f implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public static final f f7838a = new Object();

    public final Object evaluate(float f9, Object obj, Object obj2) {
        int intValue = ((Integer) obj).intValue();
        float f10 = ((float) ((intValue >> 24) & 255)) / 255.0f;
        int intValue2 = ((Integer) obj2).intValue();
        float pow = (float) Math.pow((double) (((float) ((intValue >> 16) & 255)) / 255.0f), 2.2d);
        float pow2 = (float) Math.pow((double) (((float) ((intValue >> 8) & 255)) / 255.0f), 2.2d);
        float pow3 = (float) Math.pow((double) (((float) (intValue & 255)) / 255.0f), 2.2d);
        float pow4 = (float) Math.pow((double) (((float) ((intValue2 >> 16) & 255)) / 255.0f), 2.2d);
        float g5 = h.g(((float) ((intValue2 >> 24) & 255)) / 255.0f, f10, f9, f10);
        float g9 = h.g(pow4, pow, f9, pow);
        float g10 = h.g((float) Math.pow((double) (((float) ((intValue2 >> 8) & 255)) / 255.0f), 2.2d), pow2, f9, pow2);
        float g11 = h.g((float) Math.pow((double) (((float) (intValue2 & 255)) / 255.0f), 2.2d), pow3, f9, pow3);
        int round = Math.round(((float) Math.pow((double) g9, 0.45454545454545453d)) * 255.0f) << 16;
        return Integer.valueOf(Math.round(((float) Math.pow((double) g11, 0.45454545454545453d)) * 255.0f) | round | (Math.round(g5 * 255.0f) << 24) | (Math.round(((float) Math.pow((double) g10, 0.45454545454545453d)) * 255.0f) << 8));
    }
}
