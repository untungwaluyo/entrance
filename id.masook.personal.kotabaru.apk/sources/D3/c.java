package D3;

import K.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import id.masook.personal.kotabaru.R;

public abstract class c {
    /* access modifiers changed from: private */
    public static Drawable b(Context context, int i6) {
        ColorStateList colorStateList;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(1);
        InsetDrawable insetDrawable = new InsetDrawable(gradientDrawable, i6, i6, i6, i6);
        ColorStateList valueOf = ColorStateList.valueOf(0);
        TypedValue m4 = com.bumptech.glide.c.m(context, R.attr.colorControlHighlight);
        if (m4 != null) {
            int i9 = m4.resourceId;
            if (i9 != 0) {
                colorStateList = e.d(context, i9);
            } else {
                colorStateList = ColorStateList.valueOf(m4.data);
            }
        } else {
            colorStateList = null;
        }
        if (colorStateList != null) {
            valueOf = colorStateList;
        }
        return new RippleDrawable(valueOf, (Drawable) null, insetDrawable);
    }
}
