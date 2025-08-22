package y3;

import A1.c;
import G.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.MaterialToolbar;
import d0.C0830d;
import g3.C0975a;
import g6.V;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import java.util.ArrayList;

public abstract class D {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f24387a = {R.attr.colorPrimary};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f24388b = {R.attr.colorPrimaryVariant};

    /* renamed from: c  reason: collision with root package name */
    public static final h f24389c = new h(14);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f24390d = 0;

    public static void a(Context context, AttributeSet attributeSet, int i6, int i9) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16318N, i6, i9);
        boolean z9 = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z9) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                c(context, f24388b, "Theme.MaterialComponents");
            }
        }
        c(context, f24387a, "Theme.AppCompat");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r0.getResourceId(0, -1) != -1) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(android.content.Context r5, android.util.AttributeSet r6, int[] r7, int r8, int r9, int... r10) {
        /*
            int[] r0 = g3.C0975a.f16318N
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r8, r9)
            r1 = 2
            r2 = 0
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 != 0) goto L_0x0012
            r0.recycle()
            return
        L_0x0012:
            int r1 = r10.length
            r3 = 1
            r4 = -1
            if (r1 != 0) goto L_0x001f
            int r5 = r0.getResourceId(r2, r4)
            if (r5 == r4) goto L_0x003a
        L_0x001d:
            r2 = 1
            goto L_0x003a
        L_0x001f:
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r7, r8, r9)
            int r6 = r10.length
            r7 = 0
        L_0x0025:
            if (r7 >= r6) goto L_0x0036
            r8 = r10[r7]
            int r8 = r5.getResourceId(r8, r4)
            if (r8 != r4) goto L_0x0033
            r5.recycle()
            goto L_0x003a
        L_0x0033:
            int r7 = r7 + 1
            goto L_0x0025
        L_0x0036:
            r5.recycle()
            goto L_0x001d
        L_0x003a:
            r0.recycle()
            if (r2 == 0) goto L_0x0040
            return
        L_0x0040:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant)."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.D.b(android.content.Context, android.util.AttributeSet, int[], int, int, int[]):void");
    }

    public static void c(Context context, int[] iArr, String str) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int i6 = 0;
        while (i6 < iArr.length) {
            if (obtainStyledAttributes.hasValue(i6)) {
                i6++;
            } else {
                obtainStyledAttributes.recycle();
                throw new IllegalArgumentException(c.k("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [y3.G, java.lang.Object] */
    public static void d(View view, F f9) {
        int x = ViewCompat.x(view);
        int paddingTop = view.getPaddingTop();
        int w7 = ViewCompat.w(view);
        int paddingBottom = view.getPaddingBottom();
        ? obj = new Object();
        obj.f24395a = x;
        obj.f24396b = paddingTop;
        obj.f24397c = w7;
        obj.f24398d = paddingBottom;
        ViewCompat.m0(view, new C1219j1(26, f9, obj, false));
        if (ViewCompat.H(view)) {
            ViewCompat.Z(view);
        } else {
            view.addOnAttachStateChangeListener(new C0830d(1));
        }
    }

    public static float e(Context context, int i6) {
        return TypedValue.applyDimension(1, (float) i6, context.getResources().getDisplayMetrics());
    }

    public static ArrayList f(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < materialToolbar.getChildCount(); i6++) {
            View childAt = materialToolbar.getChildAt(i6);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static boolean g(View view) {
        if (ViewCompat.s(view) == 1) {
            return true;
        }
        return false;
    }

    public static TypedArray h(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i9, int... iArr2) {
        a(context, attributeSet, i6, i9);
        b(context, attributeSet, iArr, i6, i9, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i6, i9);
    }

    public static V i(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i9, int... iArr2) {
        a(context, attributeSet, i6, i9);
        b(context, attributeSet, iArr, i6, i9, iArr2);
        return new V(context, context.obtainStyledAttributes(attributeSet, iArr, i6, i9));
    }

    public static PorterDuff.Mode j(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
