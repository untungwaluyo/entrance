package t;

import android.graphics.drawable.Drawable;

/* renamed from: t.b  reason: case insensitive filesystem */
public abstract class C1735b extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public static final double f23332a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f9, float f10, boolean z9) {
        if (!z9) {
            return f9;
        }
        return (float) (((1.0d - f23332a) * ((double) f10)) + ((double) f9));
    }

    public static float b(float f9, float f10, boolean z9) {
        if (!z9) {
            return f9 * 1.5f;
        }
        return (float) (((1.0d - f23332a) * ((double) f10)) + ((double) (f9 * 1.5f)));
    }
}
