package androidx.appcompat.widget;

import K4.c;
import V.C0194d;
import V.C0196f;
import V.C0205o;
import Y.k;
import Y.l;
import Y.n;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import id.masook.personal.kotabaru.R;
import p.C1548s;
import p.C1554v;
import p.C1560y;
import p.J;
import p.S0;
import p.T0;

public class AppCompatEditText extends EditText implements C0205o, n {

    /* renamed from: a  reason: collision with root package name */
    public final AppCompatBackgroundHelper f6952a;

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatTextHelper f6953b;

    /* renamed from: c  reason: collision with root package name */
    public final C1554v f6954c;

    /* renamed from: d  reason: collision with root package name */
    public final l f6955d;

    /* renamed from: e  reason: collision with root package name */
    public final C1554v f6956e;

    /* renamed from: f  reason: collision with root package name */
    public C1548s f6957f;

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private C1548s getSuperCaller() {
        if (this.f6957f == null) {
            this.f6957f = new C1548s(this);
        }
        return this.f6957f;
    }

    public final C0196f a(C0196f fVar) {
        this.f6955d.getClass();
        return l.a(this, fVar);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.a();
        }
        AppCompatTextHelper appCompatTextHelper = this.f6953b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k.q(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            return appCompatBackgroundHelper.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6953b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6953b.e();
    }

    public TextClassifier getTextClassifier() {
        C1554v vVar;
        if (Build.VERSION.SDK_INT >= 28 || (vVar = this.f6954c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) vVar.f21907c;
        if (textClassifier == null) {
            return J.a((TextView) vVar.f21906b);
        }
        return textClassifier;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0056, code lost:
        if (r1 != null) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006b, code lost:
        if (r1 != null) goto L_0x0058;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r8) {
        /*
            r7 = this;
            android.view.inputmethod.InputConnection r0 = super.onCreateInputConnection(r8)
            androidx.appcompat.widget.AppCompatTextHelper r1 = r7.f6953b
            r1.getClass()
            androidx.appcompat.widget.AppCompatTextHelper.h(r8, r0, r7)
            com.google.android.gms.internal.measurement.C0540e2.w(r8, r0, r7)
            if (r0 == 0) goto L_0x0078
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 > r2) goto L_0x0078
            java.lang.String[] r2 = androidx.core.view.ViewCompat.v(r7)
            if (r2 == 0) goto L_0x0078
            java.lang.String r3 = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"
            java.lang.String r4 = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES"
            r5 = 25
            if (r1 < r5) goto L_0x0029
            r8.contentMimeTypes = r2
            goto L_0x003e
        L_0x0029:
            android.os.Bundle r6 = r8.extras
            if (r6 != 0) goto L_0x0034
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            r8.extras = r6
        L_0x0034:
            android.os.Bundle r6 = r8.extras
            r6.putStringArray(r4, r2)
            android.os.Bundle r6 = r8.extras
            r6.putStringArray(r3, r2)
        L_0x003e:
            C0.a r2 = new C0.a
            r6 = 11
            r2.<init>(r7, r6)
            if (r1 < r5) goto L_0x004e
            X.d r1 = new X.d
            r1.<init>(r0, r2)
        L_0x004c:
            r0 = r1
            goto L_0x0078
        L_0x004e:
            java.lang.String[] r6 = X.c.f6273a
            if (r1 < r5) goto L_0x005a
            java.lang.String[] r1 = r8.contentMimeTypes
            if (r1 == 0) goto L_0x006e
        L_0x0058:
            r6 = r1
            goto L_0x006e
        L_0x005a:
            android.os.Bundle r1 = r8.extras
            if (r1 != 0) goto L_0x005f
            goto L_0x006e
        L_0x005f:
            java.lang.String[] r1 = r1.getStringArray(r4)
            if (r1 != 0) goto L_0x006b
            android.os.Bundle r1 = r8.extras
            java.lang.String[] r1 = r1.getStringArray(r3)
        L_0x006b:
            if (r1 == 0) goto L_0x006e
            goto L_0x0058
        L_0x006e:
            int r1 = r6.length
            if (r1 != 0) goto L_0x0072
            goto L_0x0078
        L_0x0072:
            X.e r1 = new X.e
            r1.<init>(r0, r2)
            goto L_0x004c
        L_0x0078:
            p.v r1 = r7.f6956e
            p0.b r8 = r1.c(r0, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatEditText.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30 && i6 < 33) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i6 = Build.VERSION.SDK_INT;
        boolean z9 = false;
        if (i6 < 31 && i6 >= 24 && dragEvent.getLocalState() == null && ViewCompat.v(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z9 = C1560y.a(dragEvent, this, activity);
            }
        }
        if (z9) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    public final boolean onTextContextMenuItem(int i6) {
        ClipData clipData;
        c cVar;
        int i9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31 || ViewCompat.v(this) == null || (i6 != 16908322 && i6 != 16908337)) {
            return super.onTextContextMenuItem(i6);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager == null) {
            clipData = null;
        } else {
            clipData = clipboardManager.getPrimaryClip();
        }
        if (clipData != null && clipData.getItemCount() > 0) {
            if (i10 >= 31) {
                cVar = new c(clipData, 1);
            } else {
                C0194d dVar = new C0194d();
                dVar.f5834b = clipData;
                dVar.f5835c = 1;
                cVar = dVar;
            }
            if (i6 == 16908322) {
                i9 = 0;
            } else {
                i9 = 1;
            }
            cVar.u(i9);
            ViewCompat.S(this, cVar.build());
        }
        return true;
    }

    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.e();
        }
    }

    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.f(i6);
        }
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6953b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper appCompatTextHelper = this.f6953b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.b();
        }
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(k.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z9) {
        this.f6956e.d(z9);
    }

    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f6956e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.f6952a;
        if (appCompatBackgroundHelper != null) {
            appCompatBackgroundHelper.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        AppCompatTextHelper appCompatTextHelper = this.f6953b;
        appCompatTextHelper.l(colorStateList);
        appCompatTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        AppCompatTextHelper appCompatTextHelper = this.f6953b;
        appCompatTextHelper.m(mode);
        appCompatTextHelper.b();
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        AppCompatTextHelper appCompatTextHelper = this.f6953b;
        if (appCompatTextHelper != null) {
            appCompatTextHelper.g(context, i6);
        }
    }

    public void setTextClassifier(TextClassifier textClassifier) {
        C1554v vVar;
        if (Build.VERSION.SDK_INT >= 28 || (vVar = this.f6954c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            vVar.f21907c = textClassifier;
        }
    }

    /* JADX WARNING: type inference failed for: r4v5, types: [Y.l, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, R.attr.editTextStyle);
        T0.a(context);
        S0.a(this, getContext());
        AppCompatBackgroundHelper appCompatBackgroundHelper = new AppCompatBackgroundHelper(this);
        this.f6952a = appCompatBackgroundHelper;
        appCompatBackgroundHelper.d(attributeSet, R.attr.editTextStyle);
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f6953b = appCompatTextHelper;
        appCompatTextHelper.f(attributeSet, R.attr.editTextStyle);
        appCompatTextHelper.b();
        C1554v vVar = new C1554v();
        vVar.f21906b = this;
        this.f6954c = vVar;
        this.f6955d = new Object();
        C1554v vVar2 = new C1554v((EditText) this);
        this.f6956e = vVar2;
        vVar2.b(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener a3 = vVar2.a(keyListener);
            if (a3 != keyListener) {
                super.setKeyListener(a3);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        }
    }

    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return super.getEditableText();
    }
}
