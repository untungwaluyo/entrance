package p;

import Y.k;
import Y.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatBackgroundHelper;
import androidx.appcompat.widget.AppCompatTextHelper;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.V;
import id.masook.personal.kotabaru.R;
import w.C1807a;

/* renamed from: p.o  reason: case insensitive filesystem */
public class C1541o extends AutoCompleteTextView implements n {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f21869d = {16843126};

    /* renamed from: a  reason: collision with root package name */
    public final AppCompatBackgroundHelper f21870a;

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatTextHelper f21871b;

    /* renamed from: c  reason: collision with root package name */
    public final C1554v f21872c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1541o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        T0.a(context);
        S0.a(this, getContext());
        V X2 = V.X(getContext(), attributeSet, f21869d, R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) X2.f16483c).hasValue(0)) {
            setDropDownBackgroundDrawable(X2.Q(0));
        }
        X2.Z();
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f21870a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.d(attributeSet, R.attr.autoCompleteTextViewStyle);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f21871b = appCompatTextHelper;
        appCompatTextHelper.f(attributeSet, R.attr.autoCompleteTextViewStyle);
        appCompatTextHelper.b();
        C1554v vVar = new C1554v((EditText) this);
        this.f21872c = vVar;
        vVar.b(attributeSet, R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener a3 = vVar.a(keyListener);
            if (a3 != keyListener) {
                super.setKeyListener(a3);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        AppCompatTextHelper appCompatTextHelper = this.f21871b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k.q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f21871b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f21871b.e();
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C0540e2.w(editorInfo, onCreateInputConnection, this);
        return this.f21872c.c(onCreateInputConnection, editorInfo);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f21871b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f21871b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(k.r(this, callback));
    }

    public void setDropDownBackgroundResource(int i6) {
        setDropDownBackgroundDrawable(C1807a.n(getContext(), i6));
    }

    public void setEmojiCompatEnabled(boolean z9) {
        this.f21872c.d(z9);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f21872c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21870a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        AppCompatTextHelper appCompatTextHelper = this.f21871b;
        appCompatTextHelper.l(colorStateList);
        appCompatTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        AppCompatTextHelper appCompatTextHelper = this.f21871b;
        appCompatTextHelper.m(mode);
        appCompatTextHelper.b();
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        AppCompatTextHelper appCompatTextHelper = this.f21871b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.g(context, i6);
        }
    }
}
