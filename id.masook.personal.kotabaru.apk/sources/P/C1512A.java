package p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.AbsSeekBar;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.d;
import g6.V;
import h.C1014a;
import id.masook.personal.kotabaru.R;

/* renamed from: p.A  reason: case insensitive filesystem */
public final class C1512A extends C1554v {

    /* renamed from: e  reason: collision with root package name */
    public final C1562z f21644e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f21645f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f21646g = null;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f21647h = null;

    /* renamed from: i  reason: collision with root package name */
    public boolean f21648i = false;
    public boolean j = false;

    public C1512A(C1562z zVar) {
        super((AbsSeekBar) zVar);
        this.f21644e = zVar;
    }

    public final void b(AttributeSet attributeSet, int i6) {
        super.b(attributeSet, R.attr.seekBarStyle);
        C1562z zVar = this.f21644e;
        Context context = zVar.getContext();
        int[] iArr = C1014a.f16811g;
        V X2 = V.X(context, attributeSet, iArr, R.attr.seekBarStyle);
        ViewCompat.a0(zVar, zVar.getContext(), iArr, attributeSet, (TypedArray) X2.f16483c, R.attr.seekBarStyle, 0);
        Drawable R4 = X2.R(0);
        if (R4 != null) {
            zVar.setThumb(R4);
        }
        Drawable Q = X2.Q(1);
        Drawable drawable = this.f21645f;
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
        this.f21645f = Q;
        if (Q != null) {
            Q.setCallback(zVar);
            d.A(Q, zVar.getLayoutDirection());
            if (Q.isStateful()) {
                Q.setState(zVar.getDrawableState());
            }
            f();
        }
        zVar.invalidate();
        TypedArray typedArray = (TypedArray) X2.f16483c;
        if (typedArray.hasValue(3)) {
            this.f21647h = C1524f0.c(typedArray.getInt(3, -1), this.f21647h);
            this.j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f21646g = X2.P(2);
            this.f21648i = true;
        }
        X2.Z();
        f();
    }

    public final void f() {
        Drawable drawable = this.f21645f;
        if (drawable == null) {
            return;
        }
        if (this.f21648i || this.j) {
            Drawable H8 = d.H(drawable.mutate());
            this.f21645f = H8;
            if (this.f21648i) {
                H8.setTintList(this.f21646g);
            }
            if (this.j) {
                this.f21645f.setTintMode(this.f21647h);
            }
            if (this.f21645f.isStateful()) {
                this.f21645f.setState(this.f21644e.getDrawableState());
            }
        }
    }

    public final void g(Canvas canvas) {
        int i6;
        if (this.f21645f != null) {
            C1562z zVar = this.f21644e;
            int max = zVar.getMax();
            int i9 = 1;
            if (max > 1) {
                int intrinsicWidth = this.f21645f.getIntrinsicWidth();
                int intrinsicHeight = this.f21645f.getIntrinsicHeight();
                if (intrinsicWidth >= 0) {
                    i6 = intrinsicWidth / 2;
                } else {
                    i6 = 1;
                }
                if (intrinsicHeight >= 0) {
                    i9 = intrinsicHeight / 2;
                }
                this.f21645f.setBounds(-i6, -i9, i6, i9);
                float width = ((float) ((zVar.getWidth() - zVar.getPaddingLeft()) - zVar.getPaddingRight())) / ((float) max);
                int save = canvas.save();
                canvas.translate((float) zVar.getPaddingLeft(), (float) (zVar.getHeight() / 2));
                for (int i10 = 0; i10 <= max; i10++) {
                    this.f21645f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
