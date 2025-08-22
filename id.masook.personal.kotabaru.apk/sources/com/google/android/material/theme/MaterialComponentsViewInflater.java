package com.google.android.material.theme;

import K3.v;
import M3.a;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.bumptech.glide.d;
import com.google.android.material.button.MaterialButton;
import g3.C0975a;
import i.C1066C;
import id.masook.personal.kotabaru.R;
import p.C1541o;
import p.C1556w;
import q3.c;
import y3.D;

public class MaterialComponentsViewInflater extends C1066C {
    public final C1541o a(Context context, AttributeSet attributeSet) {
        return new v(context, attributeSet);
    }

    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.widget.CompoundButton, p.w, android.view.View, B3.a] */
    public final C1556w d(Context context, AttributeSet attributeSet) {
        ? wVar = new C1556w(a.a(context, attributeSet, R.attr.radioButtonStyle, 2131887157), attributeSet);
        Context context2 = wVar.getContext();
        TypedArray h5 = D.h(context2, attributeSet, C0975a.f16339v, R.attr.radioButtonStyle, 2131887157, new int[0]);
        if (h5.hasValue(0)) {
            wVar.setButtonTintList(d.j(context2, h5, 0));
        }
        wVar.f411f = h5.getBoolean(1, false);
        h5.recycle();
        return wVar;
    }

    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(a.a(context, attributeSet, 16842884, 0), attributeSet, 16842884);
        Context context2 = appCompatTextView.getContext();
        if (com.bumptech.glide.c.n(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = C0975a.f16341y;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, 16842884, 0);
            int h5 = L3.a.h(context2, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (h5 == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, 16842884, 0);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, C0975a.x);
                    int h9 = L3.a.h(appCompatTextView.getContext(), obtainStyledAttributes3, 1, 2);
                    obtainStyledAttributes3.recycle();
                    if (h9 >= 0) {
                        appCompatTextView.setLineHeight(h9);
                    }
                }
            }
        }
        return appCompatTextView;
    }
}
