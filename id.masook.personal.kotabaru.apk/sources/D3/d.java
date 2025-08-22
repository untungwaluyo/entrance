package D3;

import M.b;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.StateSet;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f619a = {16842919};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f620b = {16842908};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f621c = {16842913, 16842919};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f622d = {16842913};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f623e = {16842910, 16842919};

    public static ColorStateList a(ColorStateList colorStateList) {
        int[] iArr = f620b;
        return new ColorStateList(new int[][]{f622d, iArr, StateSet.NOTHING}, new int[]{b(colorStateList, f621c), b(colorStateList, iArr), b(colorStateList, f619a)});
    }

    public static int b(ColorStateList colorStateList, int[] iArr) {
        int i6;
        if (colorStateList != null) {
            i6 = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        } else {
            i6 = 0;
        }
        return b.d(i6, Math.min(Color.alpha(i6) * 2, 255));
    }

    public static ColorStateList c(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 22 && i6 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(f623e, 0));
        }
        return colorStateList;
    }

    public static boolean d(int[] iArr) {
        boolean z9 = false;
        boolean z10 = false;
        for (int i6 : iArr) {
            if (i6 == 16842910) {
                z9 = true;
            } else if (i6 == 16842908 || i6 == 16842919 || i6 == 16843623) {
                z10 = true;
            }
        }
        if (!z9 || !z10) {
            return false;
        }
        return true;
    }
}
