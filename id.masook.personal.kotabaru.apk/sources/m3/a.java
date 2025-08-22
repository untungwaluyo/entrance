package M3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import id.masook.personal.kotabaru.R;
import n.C1426c;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f3928a = {16842752, R.attr.theme};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f3929b = {R.attr.materialThemeOverlay};

    public static Context a(Context context, AttributeSet attributeSet, int i6, int i9) {
        boolean z9;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3929b, i6, i9);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        if (!(context instanceof C1426c) || ((C1426c) context).f20676a != resourceId) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (resourceId == 0 || z9) {
            return context;
        }
        C1426c cVar = new C1426c(context, resourceId);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f3928a);
        int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
        obtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            cVar.getTheme().applyStyle(resourceId2, true);
        }
        return cVar;
    }
}
