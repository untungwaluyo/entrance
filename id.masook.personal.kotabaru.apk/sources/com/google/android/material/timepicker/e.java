package com.google.android.material.timepicker;

import A3.u;
import F3.g;
import F3.h;
import F3.j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import g3.C0975a;
import id.masook.personal.kotabaru.R;

public abstract class e extends ConstraintLayout {

    /* renamed from: q  reason: collision with root package name */
    public final u f14291q = new u((Object) this, 18);

    /* renamed from: r  reason: collision with root package name */
    public int f14292r;

    /* renamed from: s  reason: collision with root package name */
    public final g f14293s;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        g gVar = new g();
        this.f14293s = gVar;
        h hVar = new h(0.5f);
        j f9 = gVar.f1209a.f1191a.f();
        f9.f1235e = hVar;
        f9.f1236f = hVar;
        f9.f1237g = hVar;
        f9.f1238h = hVar;
        gVar.setShapeAppearanceModel(f9.a());
        this.f14293s.l(ColorStateList.valueOf(-1));
        ViewCompat.f0(this, this.f14293s);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0975a.f16308D, R.attr.materialClockStyle, 0);
        this.f14292r = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (view.getId() == -1) {
            view.setId(ViewCompat.f());
        }
        Handler handler = getHandler();
        if (handler != null) {
            u uVar = this.f14291q;
            handler.removeCallbacks(uVar);
            handler.post(uVar);
        }
    }

    public abstract void m();

    public final void onFinishInflate() {
        super.onFinishInflate();
        m();
    }

    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            u uVar = this.f14291q;
            handler.removeCallbacks(uVar);
            handler.post(uVar);
        }
    }

    public final void setBackgroundColor(int i6) {
        this.f14293s.l(ColorStateList.valueOf(i6));
    }
}
