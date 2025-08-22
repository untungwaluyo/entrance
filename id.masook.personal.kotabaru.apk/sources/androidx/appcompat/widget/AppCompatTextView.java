package androidx.appcompat.widget;

import M.f;
import T.d;
import V.C0212w;
import Y.b;
import Y.k;
import Y.n;
import a.C0252a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.text.PrecomputedTextCompat$Params;
import com.google.android.gms.internal.measurement.C0540e2;
import h0.C1015a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p.C1554v;
import p.J;
import p.P;
import p.Q;
import p.S;
import p.S0;
import p.T0;
import p.X;
import p.l1;
import w.C1807a;

public class AppCompatTextView extends TextView implements n, b {

    /* renamed from: a  reason: collision with root package name */
    public final AppCompatBackgroundHelper f6987a;

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatTextHelper f6988b;

    /* renamed from: c  reason: collision with root package name */
    public final C1554v f6989c;

    /* renamed from: d  reason: collision with root package name */
    public AppCompatEmojiTextHelper f6990d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6991e;

    /* renamed from: f  reason: collision with root package name */
    public C1015a f6992f;

    /* renamed from: g  reason: collision with root package name */
    public Future f6993g;

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f6990d == null) {
            this.f6990d = new AppCompatEmojiTextHelper(this);
        }
        return this.f6990d;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void g() {
        Future future = this.f6993g;
        if (future != null) {
            try {
                this.f6993g = null;
                if (future.get() == null) {
                    k.n(this, (d) null);
                    return;
                }
                throw new ClassCastException();
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    public int getAutoSizeMaxTextSize() {
        if (l1.f21860c) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            return Math.round(appCompatTextHelper.f6983i.f21742e);
        }
        return -1;
    }

    public int getAutoSizeMinTextSize() {
        if (l1.f21860c) {
            return super.getAutoSizeMinTextSize();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            return Math.round(appCompatTextHelper.f6983i.f21741d);
        }
        return -1;
    }

    public int getAutoSizeStepGranularity() {
        if (l1.f21860c) {
            return super.getAutoSizeStepGranularity();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            return Math.round(appCompatTextHelper.f6983i.f21740c);
        }
        return -1;
    }

    public int[] getAutoSizeTextAvailableSizes() {
        if (l1.f21860c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            return appCompatTextHelper.f6983i.f21743f;
        }
        return new int[0];
    }

    public int getAutoSizeTextType() {
        if (!l1.f21860c) {
            AppCompatTextHelper appCompatTextHelper = this.f6988b;
            if (appCompatTextHelper != null) {
                return appCompatTextHelper.f6983i.f21738a;
            }
            return 0;
        } else if (super.getAutoSizeTextType() == 1) {
            return 1;
        } else {
            return 0;
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k.q(super.getCustomSelectionActionModeCallback());
    }

    public int getFirstBaselineToTopHeight() {
        return k.b(this);
    }

    public int getLastBaselineToBottomHeight() {
        return k.c(this);
    }

    public P getSuperCaller() {
        if (this.f6992f == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 34) {
                this.f6992f = new S(this);
            } else if (i6 >= 28) {
                this.f6992f = new Q(this);
            } else if (i6 >= 26) {
                this.f6992f = new C1015a((Object) this);
            }
        }
        return this.f6992f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6988b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6988b.e();
    }

    public CharSequence getText() {
        g();
        return super.getText();
    }

    public TextClassifier getTextClassifier() {
        C1554v vVar;
        if (Build.VERSION.SDK_INT >= 28 || (vVar = this.f6989c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) vVar.f21907c;
        if (textClassifier == null) {
            return J.a((TextView) vVar.f21906b);
        }
        return textClassifier;
    }

    public PrecomputedTextCompat$Params getTextMetricsParamsCompat() {
        return k.e(this);
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f6988b.getClass();
        AppCompatTextHelper.h(editorInfo, onCreateInputConnection, this);
        C0540e2.w(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30 && i6 < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null && !l1.f21860c) {
            appCompatTextHelper.f6983i.a();
        }
    }

    public void onMeasure(int i6, int i9) {
        g();
        super.onMeasure(i6, i9);
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        super.onTextChanged(charSequence, i6, i9, i10);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null && !l1.f21860c) {
            X x = appCompatTextHelper.f6983i;
            if (x.f()) {
                x.a();
            }
        }
    }

    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().c(z9);
    }

    public final void setAutoSizeTextTypeUniformWithConfiguration(int i6, int i9, int i10, int i11) {
        if (l1.f21860c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i6, i9, i10, i11);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.i(i6, i9, i10, i11);
        }
    }

    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i6) {
        if (l1.f21860c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.j(iArr, i6);
        }
    }

    public void setAutoSizeTextTypeWithDefaults(int i6) {
        if (l1.f21860c) {
            super.setAutoSizeTextTypeWithDefaults(i6);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.k(i6);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(k.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().d(z9);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setFirstBaselineToTopHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().d(i6);
        } else {
            k.k(this, i6);
        }
    }

    public void setLastBaselineToBottomHeight(int i6) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().a(i6);
        } else {
            k.l(this, i6);
        }
    }

    public void setLineHeight(int i6) {
        k.m(this, i6);
    }

    public void setPrecomputedText(d dVar) {
        k.n(this, dVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6987a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        appCompatTextHelper.l(colorStateList);
        appCompatTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        appCompatTextHelper.m(mode);
        appCompatTextHelper.b();
    }

    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.g(context, i6);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        C1554v vVar;
        if (Build.VERSION.SDK_INT >= 28 || (vVar = this.f6989c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            vVar.f21907c = textClassifier;
        }
    }

    public void setTextFuture(Future<d> future) {
        this.f6993g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(PrecomputedTextCompat$Params precomputedTextCompat$Params) {
        k.p(this, precomputedTextCompat$Params);
    }

    public final void setTextSize(int i6, float f9) {
        boolean z9 = l1.f21860c;
        if (z9) {
            super.setTextSize(i6, f9);
            return;
        }
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null && !z9) {
            X x = appCompatTextHelper.f6983i;
            if (!x.f()) {
                x.g(i6, f9);
            }
        }
    }

    public final void setTypeface(Typeface typeface, int i6) {
        Typeface typeface2;
        if (!this.f6991e) {
            if (typeface == null || i6 <= 0) {
                typeface2 = null;
            } else {
                Context context = getContext();
                C0252a aVar = f.f3884a;
                if (context != null) {
                    typeface2 = Typeface.create(typeface, i6);
                } else {
                    throw new IllegalArgumentException("Context cannot be null");
                }
            }
            this.f6991e = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i6);
            } finally {
                this.f6991e = false;
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        T0.a(context);
        this.f6991e = false;
        this.f6992f = null;
        S0.a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f6987a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.d(attributeSet, i6);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f6988b = appCompatTextHelper;
        appCompatTextHelper.f(attributeSet, i6);
        appCompatTextHelper.b();
        C1554v vVar = new C1554v();
        vVar.f21906b = this;
        this.f6989c = vVar;
        getEmojiTextViewHelper().b(attributeSet, i6);
    }

    public final void setLineHeight(int i6, float f9) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 34) {
            getSuperCaller().e(i6, f9);
        } else if (i9 >= 34) {
            C0212w.k(this, i6, f9);
        } else {
            k.m(this, Math.round(TypedValue.applyDimension(i6, f9, getResources().getDisplayMetrics())));
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i9, int i10, int i11) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable n5 = i6 != 0 ? C1807a.n(context, i6) : null;
        Drawable n9 = i9 != 0 ? C1807a.n(context, i9) : null;
        Drawable n10 = i10 != 0 ? C1807a.n(context, i10) : null;
        if (i11 != 0) {
            drawable = C1807a.n(context, i11);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(n5, n9, n10, drawable);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(int i6, int i9, int i10, int i11) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable n5 = i6 != 0 ? C1807a.n(context, i6) : null;
        Drawable n9 = i9 != 0 ? C1807a.n(context, i9) : null;
        Drawable n10 = i10 != 0 ? C1807a.n(context, i10) : null;
        if (i11 != 0) {
            drawable = C1807a.n(context, i11);
        }
        setCompoundDrawablesWithIntrinsicBounds(n5, n9, n10, drawable);
        AppCompatTextHelper appCompatTextHelper = this.f6988b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }
}
