package L3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import com.bumptech.glide.c;
import g3.C0975a;
import id.masook.personal.kotabaru.R;

public final class a extends AppCompatTextView {
    public static int h(Context context, TypedArray typedArray, int... iArr) {
        int i6 = -1;
        for (int i9 = 0; i9 < iArr.length && i6 < 0; i9++) {
            int i10 = iArr[i9];
            TypedValue typedValue = new TypedValue();
            if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
                i6 = typedArray.getDimensionPixelSize(i10, -1);
            } else {
                TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, -1);
                obtainStyledAttributes.recycle();
                i6 = dimensionPixelSize;
            }
        }
        return i6;
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        if (c.n(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i6, C0975a.x);
            int h5 = h(getContext(), obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (h5 >= 0) {
                setLineHeight(h5);
            }
        }
    }
}
