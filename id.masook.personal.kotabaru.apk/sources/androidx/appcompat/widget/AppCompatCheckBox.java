package androidx.appcompat.widget;

import Y.m;
import Y.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import id.masook.personal.kotabaru.R;
import p.C1545q;
import p.S0;
import p.T0;
import w.C1807a;

public class AppCompatCheckBox extends CheckBox implements m, n {

    /* renamed from: a  reason: collision with root package name */
    public final C1545q f6948a;

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatBackgroundHelper f6949b;

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatTextHelper f6950c;

    /* renamed from: d  reason: collision with root package name */
    public AppCompatEmojiTextHelper f6951d;

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f6951d == null) {
            this.f6951d = new AppCompatEmojiTextHelper(this);
        }
        return this.f6951d;
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6950c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C1545q qVar = this.f6948a;
        if (qVar != null) {
            return qVar.f21886a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1545q qVar = this.f6948a;
        if (qVar != null) {
            return qVar.f21887b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6950c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6950c.e();
    }

    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().c(z9);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1545q qVar = this.f6948a;
        if (qVar == null) {
            return;
        }
        if (qVar.f21890e) {
            qVar.f21890e = false;
            return;
        }
        qVar.f21890e = true;
        qVar.a();
    }

    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6950c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6950c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().d(z9);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6949b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1545q qVar = this.f6948a;
        if (qVar != null) {
            qVar.f21886a = colorStateList;
            qVar.f21888c = true;
            qVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1545q qVar = this.f6948a;
        if (qVar != null) {
            qVar.f21887b = mode;
            qVar.f21889d = true;
            qVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        AppCompatTextHelper appCompatTextHelper = this.f6950c;
        appCompatTextHelper.l(colorStateList);
        appCompatTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        AppCompatTextHelper appCompatTextHelper = this.f6950c;
        appCompatTextHelper.m(mode);
        appCompatTextHelper.b();
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        T0.a(context);
        S0.a(this, getContext());
        C1545q qVar = new C1545q(this);
        this.f6948a = qVar;
        qVar.c(attributeSet, i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f6949b = appCompatBackgroundHelper;
        appCompatBackgroundHelper.d(attributeSet, i6);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f6950c = appCompatTextHelper;
        appCompatTextHelper.f(attributeSet, i6);
        getEmojiTextViewHelper().b(attributeSet, i6);
    }

    public void setButtonDrawable(int i6) {
        setButtonDrawable(C1807a.n(getContext(), i6));
    }
}
