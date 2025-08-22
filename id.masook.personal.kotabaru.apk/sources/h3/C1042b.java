package h3;

import android.util.Property;
import android.view.ViewGroup;
import id.masook.personal.kotabaru.R;

/* renamed from: h3.b  reason: case insensitive filesystem */
public final class C1042b extends Property {

    /* renamed from: a  reason: collision with root package name */
    public static final C1042b f16922a = new Property(Float.class, "childrenAlpha");

    public final Object get(Object obj) {
        Float f9 = (Float) ((ViewGroup) obj).getTag(R.id.mtrl_internal_children_alpha_tag);
        if (f9 != null) {
            return f9;
        }
        return Float.valueOf(1.0f);
    }

    public final void set(Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        Float f9 = (Float) obj2;
        float floatValue = f9.floatValue();
        viewGroup.setTag(R.id.mtrl_internal_children_alpha_tag, f9);
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            viewGroup.getChildAt(i6).setAlpha(floatValue);
        }
    }
}
