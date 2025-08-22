package p;

import Y.k;
import Y.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.AppCompatBackgroundHelper;
import androidx.appcompat.widget.AppCompatEmojiTextHelper;
import androidx.appcompat.widget.AppCompatTextHelper;
import com.google.android.gms.internal.measurement.C0540e2;
import w.C1807a;

/* renamed from: p.p  reason: case insensitive filesystem */
public final class C1543p extends CheckedTextView implements n {

    /* renamed from: a  reason: collision with root package name */
    public final C1545q f21882a = new C1545q(this);

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatBackgroundHelper f21883b;

    /* renamed from: c  reason: collision with root package name */
    public final AppCompatTextHelper f21884c;

    /* renamed from: d  reason: collision with root package name */
    public AppCompatEmojiTextHelper f21885d;

    /* JADX INFO: finally extract failed */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Can't wrap try/catch for region: R(13:0|1|2|(2:6|7)|9|10|(1:14)|15|(1:17)|18|(1:20)|21|22) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0069 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1543p(android.content.Context r10, android.util.AttributeSet r11) {
        /*
            r9 = this;
            p.T0.a(r10)
            r7 = 2130903240(0x7f0300c8, float:1.7413292E38)
            r9.<init>(r10, r11, r7)
            android.content.Context r10 = r9.getContext()
            p.S0.a(r9, r10)
            androidx.appcompat.widget.AppCompatTextHelper r10 = new androidx.appcompat.widget.AppCompatTextHelper
            r10.<init>(r9)
            r9.f21884c = r10
            r10.f(r11, r7)
            r10.b()
            androidx.appcompat.widget.AppCompatBackgroundHelper r10 = new androidx.appcompat.widget.AppCompatBackgroundHelper
            r10.<init>(r9)
            r9.f21883b = r10
            r10.d(r11, r7)
            p.q r10 = new p.q
            r10.<init>(r9)
            r9.f21882a = r10
            android.content.Context r10 = r9.getContext()
            int[] r2 = h.C1014a.f16815l
            g6.V r10 = g6.V.X(r10, r11, r2, r7)
            java.lang.Object r0 = r10.f16483c
            r8 = r0
            android.content.res.TypedArray r8 = (android.content.res.TypedArray) r8
            android.content.Context r1 = r9.getContext()
            r6 = 0
            java.lang.Object r0 = r10.f16483c
            r4 = r0
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            r0 = r9
            r3 = r11
            r5 = r7
            androidx.core.view.ViewCompat.a0(r0, r1, r2, r3, r4, r5, r6)
            r0 = 1
            boolean r1 = r8.hasValue(r0)     // Catch:{ all -> 0x0067 }
            r2 = 0
            if (r1 == 0) goto L_0x0069
            int r0 = r8.getResourceId(r0, r2)     // Catch:{ all -> 0x0067 }
            if (r0 == 0) goto L_0x0069
            android.content.Context r1 = r9.getContext()     // Catch:{ NotFoundException -> 0x0069 }
            android.graphics.drawable.Drawable r0 = w.C1807a.n(r1, r0)     // Catch:{ NotFoundException -> 0x0069 }
            r9.setCheckMarkDrawable((android.graphics.drawable.Drawable) r0)     // Catch:{ NotFoundException -> 0x0069 }
            goto L_0x0080
        L_0x0067:
            r11 = move-exception
            goto L_0x00ad
        L_0x0069:
            boolean r0 = r8.hasValue(r2)     // Catch:{ all -> 0x0067 }
            if (r0 == 0) goto L_0x0080
            int r0 = r8.getResourceId(r2, r2)     // Catch:{ all -> 0x0067 }
            if (r0 == 0) goto L_0x0080
            android.content.Context r1 = r9.getContext()     // Catch:{ all -> 0x0067 }
            android.graphics.drawable.Drawable r0 = w.C1807a.n(r1, r0)     // Catch:{ all -> 0x0067 }
            r9.setCheckMarkDrawable((android.graphics.drawable.Drawable) r0)     // Catch:{ all -> 0x0067 }
        L_0x0080:
            r0 = 2
            boolean r1 = r8.hasValue(r0)     // Catch:{ all -> 0x0067 }
            if (r1 == 0) goto L_0x008e
            android.content.res.ColorStateList r0 = r10.P(r0)     // Catch:{ all -> 0x0067 }
            r9.setCheckMarkTintList(r0)     // Catch:{ all -> 0x0067 }
        L_0x008e:
            r0 = 3
            boolean r1 = r8.hasValue(r0)     // Catch:{ all -> 0x0067 }
            if (r1 == 0) goto L_0x00a2
            r1 = -1
            int r0 = r8.getInt(r0, r1)     // Catch:{ all -> 0x0067 }
            r1 = 0
            android.graphics.PorterDuff$Mode r0 = p.C1524f0.c(r0, r1)     // Catch:{ all -> 0x0067 }
            r9.setCheckMarkTintMode(r0)     // Catch:{ all -> 0x0067 }
        L_0x00a2:
            r10.Z()
            androidx.appcompat.widget.AppCompatEmojiTextHelper r10 = r9.getEmojiTextViewHelper()
            r10.b(r11, r7)
            return
        L_0x00ad:
            r10.Z()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1543p.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f21885d == null) {
            this.f21885d = new AppCompatEmojiTextHelper(this);
        }
        return this.f21885d;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper appCompatTextHelper = this.f21884c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        C1545q qVar = this.f21882a;
        if (qVar != null) {
            qVar.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k.q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C1545q qVar = this.f21882a;
        if (qVar != null) {
            return qVar.f21886a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C1545q qVar = this.f21882a;
        if (qVar != null) {
            return qVar.f21887b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f21884c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f21884c.e();
    }

    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C0540e2.w(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().c(z9);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C1545q qVar = this.f21882a;
        if (qVar == null) {
            return;
        }
        if (qVar.f21890e) {
            qVar.f21890e = false;
            return;
        }
        qVar.f21890e = true;
        qVar.b();
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f21884c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f21884c;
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

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f21883b;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C1545q qVar = this.f21882a;
        if (qVar != null) {
            qVar.f21886a = colorStateList;
            qVar.f21888c = true;
            qVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C1545q qVar = this.f21882a;
        if (qVar != null) {
            qVar.f21887b = mode;
            qVar.f21889d = true;
            qVar.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        AppCompatTextHelper appCompatTextHelper = this.f21884c;
        appCompatTextHelper.l(colorStateList);
        appCompatTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        AppCompatTextHelper appCompatTextHelper = this.f21884c;
        appCompatTextHelper.m(mode);
        appCompatTextHelper.b();
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        AppCompatTextHelper appCompatTextHelper = this.f21884c;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.g(context, i6);
        }
    }

    public void setCheckMarkDrawable(int i6) {
        setCheckMarkDrawable(C1807a.n(getContext(), i6));
    }
}
