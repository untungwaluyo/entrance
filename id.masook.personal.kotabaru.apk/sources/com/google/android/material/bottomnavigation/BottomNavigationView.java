package com.google.android.material.bottomnavigation;

import A3.t;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import b3.B;
import g3.C0975a;
import g6.V;
import id.masook.personal.kotabaru.R;
import m3.b;
import m3.c;
import m3.d;
import y3.D;

public class BottomNavigationView extends t {
    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        V i6 = D.i(getContext(), attributeSet, C0975a.f16321c, R.attr.bottomNavigationStyle, 2131886930, new int[0]);
        TypedArray typedArray = (TypedArray) i6.f16483c;
        setItemHorizontalTranslationEnabled(typedArray.getBoolean(2, true));
        if (typedArray.hasValue(0)) {
            setMinimumHeight(typedArray.getDimensionPixelSize(0, 0));
        }
        typedArray.getBoolean(1, true);
        i6.Z();
        D.d(this, new B(24));
    }

    public int getMaxItemCount() {
        return 5;
    }

    public final void onMeasure(int i6, int i9) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i9) != 1073741824 && suggestedMinimumHeight > 0) {
            int paddingTop = getPaddingTop();
            i9 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i9), getPaddingBottom() + paddingTop + suggestedMinimumHeight), 1073741824);
        }
        super.onMeasure(i6, i9);
    }

    public void setItemHorizontalTranslationEnabled(boolean z9) {
        b bVar = (b) getMenuView();
        if (bVar.f20558L != z9) {
            bVar.setItemHorizontalTranslationEnabled(z9);
            getPresenter().e(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(c cVar) {
        setOnItemReselectedListener(cVar);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(d dVar) {
        setOnItemSelectedListener(dVar);
    }
}
