package p;

import M.b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import g6.V;
import h.C1014a;

public abstract class S0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f21722a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f21723b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f21724c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f21725d = {16842919};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f21726e = {16842912};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f21727f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f21728g = new int[1];

    public static void a(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C1014a.j);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                view.getClass().toString();
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i6) {
        ColorStateList d9 = d(context, i6);
        if (d9 != null && d9.isStateful()) {
            return d9.getColorForState(f21723b, d9.getDefaultColor());
        }
        ThreadLocal threadLocal = f21722a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f9 = typedValue.getFloat();
        int c9 = c(context, i6);
        return b.d(c9, Math.round(((float) Color.alpha(c9)) * f9));
    }

    public static int c(Context context, int i6) {
        int[] iArr = f21728g;
        iArr[0] = i6;
        V W8 = V.W(context, (AttributeSet) null, iArr);
        try {
            return ((TypedArray) W8.f16483c).getColor(0, 0);
        } finally {
            W8.Z();
        }
    }

    public static ColorStateList d(Context context, int i6) {
        int[] iArr = f21728g;
        iArr[0] = i6;
        V W8 = V.W(context, (AttributeSet) null, iArr);
        try {
            return W8.P(0);
        } finally {
            W8.Z();
        }
    }
}
