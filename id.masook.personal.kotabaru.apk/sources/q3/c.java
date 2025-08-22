package q3;

import K5.e;
import M3.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.datastore.preferences.protobuf.i0;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import c1.K;
import com.bumptech.glide.d;
import g3.C0975a;
import g6.V;
import id.masook.personal.kotabaru.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import w.C1807a;
import y3.D;

public final class c extends AppCompatCheckBox {

    /* renamed from: A  reason: collision with root package name */
    public static final int[][] f22339A = {new int[]{16842910, R.attr.state_error}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: B  reason: collision with root package name */
    public static final int f22340B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f22341y = {R.attr.state_indeterminate};

    /* renamed from: z  reason: collision with root package name */
    public static final int[] f22342z = {R.attr.state_error};

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashSet f22343e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashSet f22344f = new LinkedHashSet();

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f22345g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f22346h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f22347i;
    public boolean j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f22348k;

    /* renamed from: l  reason: collision with root package name */
    public Drawable f22349l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f22350m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f22351n;

    /* renamed from: o  reason: collision with root package name */
    public ColorStateList f22352o;

    /* renamed from: p  reason: collision with root package name */
    public ColorStateList f22353p;

    /* renamed from: q  reason: collision with root package name */
    public PorterDuff.Mode f22354q;

    /* renamed from: r  reason: collision with root package name */
    public int f22355r;

    /* renamed from: s  reason: collision with root package name */
    public int[] f22356s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f22357t;

    /* renamed from: u  reason: collision with root package name */
    public CharSequence f22358u;

    /* renamed from: v  reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f22359v;

    /* renamed from: w  reason: collision with root package name */
    public final AnimatedVectorDrawableCompat f22360w = AnimatedVectorDrawableCompat.a(getContext(), R.drawable.mtrl_checkbox_button_checked_unchecked);
    public final a x = new a(this);

    public c(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.checkboxStyle, 2131887156), attributeSet, R.attr.checkboxStyle);
        Context context2 = getContext();
        this.f22349l = K.j(this);
        this.f22352o = getSuperButtonTintList();
        setSupportButtonTintList((ColorStateList) null);
        V i6 = D.i(context2, attributeSet, C0975a.f16338u, R.attr.checkboxStyle, 2131887156, new int[0]);
        this.f22350m = i6.Q(2);
        Drawable drawable = this.f22349l;
        TypedArray typedArray = (TypedArray) i6.f16483c;
        if (drawable != null && com.bumptech.glide.c.n(context2, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f22340B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f22349l = C1807a.n(context2, R.drawable.mtrl_checkbox_button);
                this.f22351n = true;
                if (this.f22350m == null) {
                    this.f22350m = C1807a.n(context2, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f22353p = d.k(context2, i6, 3);
        this.f22354q = D.j(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f22346h = typedArray.getBoolean(10, false);
        this.f22347i = typedArray.getBoolean(6, true);
        this.j = typedArray.getBoolean(9, false);
        this.f22348k = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        i6.Z();
        a();
    }

    private String getButtonStateDescription() {
        int i6 = this.f22355r;
        if (i6 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        if (i6 == 0) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_unchecked);
        }
        return getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f22345g == null) {
            int o5 = e.o(this, R.attr.colorControlActivated);
            int o9 = e.o(this, R.attr.colorError);
            int o10 = e.o(this, R.attr.colorSurface);
            int o11 = e.o(this, R.attr.colorOnSurface);
            this.f22345g = new ColorStateList(f22339A, new int[]{e.t(1.0f, o10, o9), e.t(1.0f, o10, o5), e.t(0.54f, o10, o11), e.t(0.38f, o10, o11), e.t(0.38f, o10, o11)});
        }
        return this.f22345g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f22352o;
        if (colorStateList != null) {
            return colorStateList;
        }
        if (super.getButtonTintList() != null) {
            return super.getButtonTintList();
        }
        return getSupportButtonTintList();
    }

    public final void a() {
        LayerDrawable layerDrawable;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        this.f22349l = i0.d(this.f22349l, this.f22352o, getButtonTintMode());
        this.f22350m = i0.d(this.f22350m, this.f22353p, this.f22354q);
        if (this.f22351n) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.f22360w;
            if (animatedVectorDrawableCompat != null) {
                a aVar = this.x;
                animatedVectorDrawableCompat.d(aVar);
                animatedVectorDrawableCompat.c(aVar);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                Drawable drawable = this.f22349l;
                if ((drawable instanceof AnimatedStateListDrawable) && animatedVectorDrawableCompat != null) {
                    ((AnimatedStateListDrawable) drawable).addTransition(R.id.checked, R.id.unchecked, animatedVectorDrawableCompat, false);
                    ((AnimatedStateListDrawable) this.f22349l).addTransition(R.id.indeterminate, R.id.unchecked, animatedVectorDrawableCompat, false);
                }
            }
        }
        Drawable drawable2 = this.f22349l;
        if (!(drawable2 == null || (colorStateList2 = this.f22352o) == null)) {
            drawable2.setTintList(colorStateList2);
        }
        Drawable drawable3 = this.f22350m;
        if (!(drawable3 == null || (colorStateList = this.f22353p) == null)) {
            drawable3.setTintList(colorStateList);
        }
        Drawable drawable4 = this.f22349l;
        Drawable drawable5 = this.f22350m;
        if (drawable4 == null) {
            drawable4 = drawable5;
        } else if (drawable5 != null) {
            int intrinsicWidth = drawable5.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable4.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable5.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable4.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable4.getIntrinsicWidth() || intrinsicHeight > drawable4.getIntrinsicHeight()) {
                float f9 = ((float) intrinsicWidth) / ((float) intrinsicHeight);
                if (f9 >= ((float) drawable4.getIntrinsicWidth()) / ((float) drawable4.getIntrinsicHeight())) {
                    int intrinsicWidth2 = drawable4.getIntrinsicWidth();
                    intrinsicHeight = (int) (((float) intrinsicWidth2) / f9);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable4.getIntrinsicHeight();
                    intrinsicWidth = (int) (f9 * ((float) intrinsicHeight));
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                layerDrawable = new LayerDrawable(new Drawable[]{drawable4, drawable5});
                layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
                layerDrawable.setLayerGravity(1, 17);
            } else {
                layerDrawable = new LayerDrawable(new Drawable[]{drawable4, drawable5});
                int max = Math.max((drawable4.getIntrinsicWidth() - intrinsicWidth) / 2, 0);
                int max2 = Math.max((drawable4.getIntrinsicHeight() - intrinsicHeight) / 2, 0);
                layerDrawable.setLayerInset(1, max, max2, max, max2);
            }
            drawable4 = layerDrawable;
        }
        super.setButtonDrawable(drawable4);
        refreshDrawableState();
    }

    public Drawable getButtonDrawable() {
        return this.f22349l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f22350m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f22353p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f22354q;
    }

    public ColorStateList getButtonTintList() {
        return this.f22352o;
    }

    public int getCheckedState() {
        return this.f22355r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f22348k;
    }

    public final boolean isChecked() {
        if (this.f22355r == 1) {
            return true;
        }
        return false;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22346h && this.f22352o == null && this.f22353p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f22341y);
        }
        if (this.j) {
            View.mergeDrawableStates(onCreateDrawableState, f22342z);
        }
        int i9 = 0;
        while (true) {
            if (i9 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i10 = onCreateDrawableState[i9];
            if (i10 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            } else if (i10 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i9] = 16842912;
                break;
            } else {
                i9++;
            }
        }
        this.f22356s = copyOf;
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        Drawable j5;
        int i6;
        if (!this.f22347i || !TextUtils.isEmpty(getText()) || (j5 = K.j(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        if (D.g(this)) {
            i6 = -1;
        } else {
            i6 = 1;
        }
        int width = ((getWidth() - j5.getIntrinsicWidth()) / 2) * i6;
        int save = canvas.save();
        canvas.translate((float) width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = j5.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.j) {
            accessibilityNodeInfo.setText(accessibilityNodeInfo.getText() + ", " + this.f22348k);
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        setCheckedState(bVar.f22338a);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, q3.b, android.os.Parcelable] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f22338a = getCheckedState();
        return baseSavedState;
    }

    public void setButtonDrawable(int i6) {
        setButtonDrawable(C1807a.n(getContext(), i6));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f22350m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i6) {
        setButtonIconDrawable(C1807a.n(getContext(), i6));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f22353p != colorStateList) {
            this.f22353p = colorStateList;
            a();
        }
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f22354q != mode) {
            this.f22354q = mode;
            a();
        }
    }

    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f22352o != colorStateList) {
            this.f22352o = colorStateList;
            a();
        }
    }

    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z9) {
        this.f22347i = z9;
    }

    public void setChecked(boolean z9) {
        setCheckedState(z9 ? 1 : 0);
    }

    public void setCheckedState(int i6) {
        boolean z9;
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f22355r != i6) {
            this.f22355r = i6;
            if (i6 == 1) {
                z9 = true;
            } else {
                z9 = false;
            }
            super.setChecked(z9);
            refreshDrawableState();
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 30 && this.f22358u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (!this.f22357t) {
                this.f22357t = true;
                LinkedHashSet linkedHashSet = this.f22344f;
                if (linkedHashSet != null) {
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw A1.c.f(it);
                    }
                }
                if (!(this.f22355r == 2 || (onCheckedChangeListener = this.f22359v) == null)) {
                    onCheckedChangeListener.onCheckedChanged(this, isChecked());
                }
                if (i9 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                    autofillManager.notifyValueChanged(this);
                }
                this.f22357t = false;
            }
        }
    }

    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f22348k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i6) {
        CharSequence charSequence;
        if (i6 != 0) {
            charSequence = getResources().getText(i6);
        } else {
            charSequence = null;
        }
        setErrorAccessibilityLabel(charSequence);
    }

    public void setErrorShown(boolean z9) {
        if (this.j != z9) {
            this.j = z9;
            refreshDrawableState();
            Iterator it = this.f22343e.iterator();
            if (it.hasNext()) {
                throw A1.c.f(it);
            }
        }
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f22359v = onCheckedChangeListener;
    }

    public void setStateDescription(CharSequence charSequence) {
        this.f22358u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 30 && charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f22346h = z9;
        if (z9) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList((ColorStateList) null);
        }
    }

    public final void toggle() {
        setChecked(!isChecked());
    }

    public void setButtonDrawable(Drawable drawable) {
        this.f22349l = drawable;
        this.f22351n = false;
        a();
    }
}
