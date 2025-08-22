package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import b3.C0403z;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import s.C1684a;
import t.C1734a;

public class CardView extends FrameLayout {

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f7155f = {16842801};

    /* renamed from: g  reason: collision with root package name */
    public static final C0403z f7156g = new C0403z(29);

    /* renamed from: a  reason: collision with root package name */
    public boolean f7157a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f7158b;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f7159c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f7160d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final C1219j1 f7161e;

    public CardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.cardViewStyle);
        ColorStateList colorStateList;
        int i6;
        Rect rect = new Rect();
        this.f7159c = rect;
        C1219j1 j1Var = new C1219j1((Object) this, 22);
        this.f7161e = j1Var;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1684a.f22889a, R.attr.cardViewStyle, R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            colorStateList = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f7155f);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i6 = getResources().getColor(R.color.cardview_light_background);
            } else {
                i6 = getResources().getColor(R.color.cardview_dark_background);
            }
            colorStateList = ColorStateList.valueOf(i6);
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f7157a = obtainStyledAttributes.getBoolean(7, false);
        this.f7158b = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        C0403z zVar = f7156g;
        C1734a aVar = new C1734a(colorStateList, dimension);
        j1Var.f19015b = aVar;
        setBackgroundDrawable(aVar);
        setClipToOutline(true);
        setElevation(dimension2);
        zVar.i(j1Var, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C1734a) ((Drawable) this.f7161e.f19015b)).f23329h;
    }

    public float getCardElevation() {
        return ((CardView) this.f7161e.f19016c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f7159c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f7159c.left;
    }

    public int getContentPaddingRight() {
        return this.f7159c.right;
    }

    public int getContentPaddingTop() {
        return this.f7159c.top;
    }

    public float getMaxCardElevation() {
        return ((C1734a) ((Drawable) this.f7161e.f19015b)).f23326e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f7158b;
    }

    public float getRadius() {
        return ((C1734a) ((Drawable) this.f7161e.f19015b)).f23322a;
    }

    public boolean getUseCompatPadding() {
        return this.f7157a;
    }

    public final void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
    }

    public void setCardBackgroundColor(int i6) {
        ColorStateList valueOf = ColorStateList.valueOf(i6);
        C1734a aVar = (C1734a) ((Drawable) this.f7161e.f19015b);
        if (valueOf == null) {
            aVar.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        aVar.f23329h = valueOf;
        aVar.f23323b.setColor(valueOf.getColorForState(aVar.getState(), aVar.f23329h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f9) {
        ((CardView) this.f7161e.f19016c).setElevation(f9);
    }

    public void setMaxCardElevation(float f9) {
        f7156g.i(this.f7161e, f9);
    }

    public void setMinimumHeight(int i6) {
        super.setMinimumHeight(i6);
    }

    public void setMinimumWidth(int i6) {
        super.setMinimumWidth(i6);
    }

    public final void setPadding(int i6, int i9, int i10, int i11) {
    }

    public final void setPaddingRelative(int i6, int i9, int i10, int i11) {
    }

    public void setPreventCornerOverlap(boolean z9) {
        if (z9 != this.f7158b) {
            this.f7158b = z9;
            C0403z zVar = f7156g;
            C1219j1 j1Var = this.f7161e;
            zVar.i(j1Var, ((C1734a) ((Drawable) j1Var.f19015b)).f23326e);
        }
    }

    public void setRadius(float f9) {
        C1734a aVar = (C1734a) ((Drawable) this.f7161e.f19015b);
        if (f9 != aVar.f23322a) {
            aVar.f23322a = f9;
            aVar.b((Rect) null);
            aVar.invalidateSelf();
        }
    }

    public void setUseCompatPadding(boolean z9) {
        if (this.f7157a != z9) {
            this.f7157a = z9;
            C0403z zVar = f7156g;
            C1219j1 j1Var = this.f7161e;
            zVar.i(j1Var, ((C1734a) ((Drawable) j1Var.f19015b)).f23326e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        C1734a aVar = (C1734a) ((Drawable) this.f7161e.f19015b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f23329h = colorStateList;
        aVar.f23323b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f23329h.getDefaultColor()));
        aVar.invalidateSelf();
    }
}
