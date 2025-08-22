package B3;

import K5.e;
import android.content.res.ColorStateList;
import id.masook.personal.kotabaru.R;
import p.C1556w;

public final class a extends C1556w {

    /* renamed from: g  reason: collision with root package name */
    public static final int[][] f409g = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f410e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f411f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f410e == null) {
            int o5 = e.o(this, R.attr.colorControlActivated);
            int o9 = e.o(this, R.attr.colorOnSurface);
            int o10 = e.o(this, R.attr.colorSurface);
            this.f410e = new ColorStateList(f409g, new int[]{e.t(1.0f, o10, o5), e.t(0.54f, o10, o9), e.t(0.38f, o10, o9), e.t(0.38f, o10, o9)});
        }
        return this.f410e;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f411f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f411f = z9;
        if (z9) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList((ColorStateList) null);
        }
    }
}
