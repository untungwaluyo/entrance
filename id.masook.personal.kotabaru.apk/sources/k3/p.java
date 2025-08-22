package K3;

import B8.g;
import C0.a;
import D3.c;
import W.b;
import Y.k;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.d;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import g6.V;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.j;
import w.C1807a;
import y3.D;

public final class p extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f3455a;

    /* renamed from: b  reason: collision with root package name */
    public final FrameLayout f3456b;

    /* renamed from: c  reason: collision with root package name */
    public final CheckableImageButton f3457c;

    /* renamed from: d  reason: collision with root package name */
    public ColorStateList f3458d;

    /* renamed from: e  reason: collision with root package name */
    public PorterDuff.Mode f3459e;

    /* renamed from: f  reason: collision with root package name */
    public View.OnLongClickListener f3460f;

    /* renamed from: g  reason: collision with root package name */
    public final CheckableImageButton f3461g;

    /* renamed from: h  reason: collision with root package name */
    public final o f3462h;

    /* renamed from: i  reason: collision with root package name */
    public int f3463i = 0;
    public final LinkedHashSet j = new LinkedHashSet();

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f3464k;

    /* renamed from: l  reason: collision with root package name */
    public PorterDuff.Mode f3465l;

    /* renamed from: m  reason: collision with root package name */
    public int f3466m;

    /* renamed from: n  reason: collision with root package name */
    public ImageView.ScaleType f3467n;

    /* renamed from: o  reason: collision with root package name */
    public View.OnLongClickListener f3468o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f3469p;

    /* renamed from: q  reason: collision with root package name */
    public final AppCompatTextView f3470q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3471r;

    /* renamed from: s  reason: collision with root package name */
    public EditText f3472s;

    /* renamed from: t  reason: collision with root package name */
    public final AccessibilityManager f3473t;

    /* renamed from: u  reason: collision with root package name */
    public a f3474u;

    /* renamed from: v  reason: collision with root package name */
    public final l f3475v = new l(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(TextInputLayout textInputLayout, V v9) {
        super(textInputLayout.getContext());
        CharSequence text;
        TextInputLayout textInputLayout2 = textInputLayout;
        V v10 = v9;
        m mVar = new m(this);
        this.f3473t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f3455a = textInputLayout2;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f3456b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton a3 = a(this, from, R.id.text_input_error_icon);
        this.f3457c = a3;
        CheckableImageButton a7 = a(frameLayout, from, R.id.text_input_end_icon);
        this.f3461g = a7;
        this.f3462h = new o(this, v10);
        CharSequence charSequence = null;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
        this.f3470q = appCompatTextView;
        TypedArray typedArray = (TypedArray) v10.f16483c;
        if (typedArray.hasValue(38)) {
            this.f3458d = d.k(getContext(), v10, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f3459e = D.j(typedArray.getInt(39, -1), (PorterDuff.Mode) null);
        }
        if (typedArray.hasValue(37)) {
            i(v10.Q(37));
        }
        a3.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        ViewCompat.j0(a3, 2);
        a3.setClickable(false);
        a3.setPressable(false);
        a3.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f3464k = d.k(getContext(), v10, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f3465l = D.j(typedArray.getInt(33, -1), (PorterDuff.Mode) null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && a7.getContentDescription() != (text = typedArray.getText(27))) {
                a7.setContentDescription(text);
            }
            a7.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f3464k = d.k(getContext(), v10, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f3465l = D.j(typedArray.getInt(55, -1), (PorterDuff.Mode) null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (a7.getContentDescription() != text2) {
                a7.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize >= 0) {
            if (dimensionPixelSize != this.f3466m) {
                this.f3466m = dimensionPixelSize;
                a7.setMinimumWidth(dimensionPixelSize);
                a7.setMinimumHeight(dimensionPixelSize);
                a3.setMinimumWidth(dimensionPixelSize);
                a3.setMinimumHeight(dimensionPixelSize);
            }
            if (typedArray.hasValue(31)) {
                ImageView.ScaleType d9 = g.d(typedArray.getInt(31, -1));
                this.f3467n = d9;
                a7.setScaleType(d9);
                a3.setScaleType(d9);
            }
            appCompatTextView.setVisibility(8);
            appCompatTextView.setId(R.id.textinput_suffix_text);
            appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
            ViewCompat.d0(appCompatTextView, 1);
            k.o(appCompatTextView, typedArray.getResourceId(72, 0));
            if (typedArray.hasValue(73)) {
                appCompatTextView.setTextColor(v10.P(73));
            }
            CharSequence text3 = typedArray.getText(71);
            this.f3469p = !TextUtils.isEmpty(text3) ? text3 : charSequence;
            appCompatTextView.setText(text3);
            n();
            frameLayout.addView(a7);
            addView(appCompatTextView);
            addView(frameLayout);
            addView(a3);
            textInputLayout2.f14248t0.add(mVar);
            if (textInputLayout2.f14228d != null) {
                mVar.a(textInputLayout2);
            }
            addOnAttachStateChangeListener(new n(this, 0));
            return;
        }
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i6) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i6);
        if (Build.VERSION.SDK_INT <= 22) {
            checkableImageButton.setBackground(c.b(checkableImageButton.getContext(), (int) D.e(checkableImageButton.getContext(), 4)));
        }
        if (d.s(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final q b() {
        q eVar;
        int i6 = this.f3463i;
        o oVar = this.f3462h;
        SparseArray sparseArray = oVar.f3451a;
        q qVar = (q) sparseArray.get(i6);
        if (qVar == null) {
            p pVar = oVar.f3452b;
            if (i6 == -1) {
                eVar = new e(pVar, 0);
            } else if (i6 == 0) {
                eVar = new e(pVar, 1);
            } else if (i6 == 1) {
                qVar = new w(pVar, oVar.f3454d);
                sparseArray.append(i6, qVar);
            } else if (i6 == 2) {
                eVar = new d(pVar);
            } else if (i6 == 3) {
                eVar = new k(pVar);
            } else {
                throw new IllegalArgumentException(j.e(i6, "Invalid end icon mode: "));
            }
            qVar = eVar;
            sparseArray.append(i6, qVar);
        }
        return qVar;
    }

    public final int c() {
        int i6;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f3461g;
            i6 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            i6 = 0;
        }
        return ViewCompat.w(this.f3470q) + ViewCompat.w(this) + i6;
    }

    public final boolean d() {
        if (this.f3456b.getVisibility() == 0 && this.f3461g.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.f3457c.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void f(boolean z9) {
        boolean z10;
        boolean isActivated;
        boolean z11;
        q b9 = b();
        boolean k2 = b9.k();
        CheckableImageButton checkableImageButton = this.f3461g;
        boolean z12 = true;
        if (!k2 || (z11 = checkableImageButton.f14081d) == b9.l()) {
            z10 = false;
        } else {
            checkableImageButton.setChecked(!z11);
            z10 = true;
        }
        if (!(b9 instanceof k) || (isActivated = checkableImageButton.isActivated()) == b9.j()) {
            z12 = z10;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z9 || z12) {
            g.q(this.f3455a, checkableImageButton, this.f3464k);
        }
    }

    public final void g(int i6) {
        boolean z9;
        Drawable drawable;
        if (this.f3463i != i6) {
            q b9 = b();
            a aVar = this.f3474u;
            AccessibilityManager accessibilityManager = this.f3473t;
            if (!(aVar == null || accessibilityManager == null)) {
                accessibilityManager.removeTouchExplorationStateChangeListener(new b(aVar));
            }
            CharSequence charSequence = null;
            this.f3474u = null;
            b9.s();
            this.f3463i = i6;
            Iterator it = this.j.iterator();
            if (!it.hasNext()) {
                if (i6 != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                h(z9);
                q b10 = b();
                int i9 = this.f3462h.f3453c;
                if (i9 == 0) {
                    i9 = b10.d();
                }
                if (i9 != 0) {
                    drawable = C1807a.n(getContext(), i9);
                } else {
                    drawable = null;
                }
                CheckableImageButton checkableImageButton = this.f3461g;
                checkableImageButton.setImageDrawable(drawable);
                TextInputLayout textInputLayout = this.f3455a;
                if (drawable != null) {
                    g.b(textInputLayout, checkableImageButton, this.f3464k, this.f3465l);
                    g.q(textInputLayout, checkableImageButton, this.f3464k);
                }
                int c9 = b10.c();
                if (c9 != 0) {
                    charSequence = getResources().getText(c9);
                }
                if (checkableImageButton.getContentDescription() != charSequence) {
                    checkableImageButton.setContentDescription(charSequence);
                }
                checkableImageButton.setCheckable(b10.k());
                if (b10.i(textInputLayout.getBoxBackgroundMode())) {
                    b10.r();
                    a h5 = b10.h();
                    this.f3474u = h5;
                    if (!(h5 == null || accessibilityManager == null || !ViewCompat.H(this))) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new b(this.f3474u));
                    }
                    View.OnClickListener f9 = b10.f();
                    View.OnLongClickListener onLongClickListener = this.f3468o;
                    checkableImageButton.setOnClickListener(f9);
                    g.s(checkableImageButton, onLongClickListener);
                    EditText editText = this.f3472s;
                    if (editText != null) {
                        b10.m(editText);
                        j(b10);
                    }
                    g.b(textInputLayout, checkableImageButton, this.f3464k, this.f3465l);
                    f(true);
                    return;
                }
                throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i6);
            }
            throw A1.c.f(it);
        }
    }

    public final void h(boolean z9) {
        int i6;
        if (d() != z9) {
            if (z9) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            this.f3461g.setVisibility(i6);
            k();
            m();
            this.f3455a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f3457c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        g.b(this.f3455a, checkableImageButton, this.f3458d, this.f3459e);
    }

    public final void j(q qVar) {
        if (this.f3472s != null) {
            if (qVar.e() != null) {
                this.f3472s.setOnFocusChangeListener(qVar.e());
            }
            if (qVar.g() != null) {
                this.f3461g.setOnFocusChangeListener(qVar.g());
            }
        }
    }

    public final void k() {
        int i6;
        char c9;
        int i9 = 8;
        if (this.f3461g.getVisibility() != 0 || e()) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        this.f3456b.setVisibility(i6);
        if (this.f3469p == null || this.f3471r) {
            c9 = 8;
        } else {
            c9 = 0;
        }
        if (d() || e() || c9 == 0) {
            i9 = 0;
        }
        setVisibility(i9);
    }

    public final void l() {
        int i6;
        CheckableImageButton checkableImageButton = this.f3457c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f3455a;
        if (drawable == null || !textInputLayout.j.f3503q || !textInputLayout.m()) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        checkableImageButton.setVisibility(i6);
        k();
        m();
        if (this.f3463i == 0) {
            textInputLayout.q();
        }
    }

    public final void m() {
        int i6;
        TextInputLayout textInputLayout = this.f3455a;
        if (textInputLayout.f14228d != null) {
            if (d() || e()) {
                i6 = 0;
            } else {
                i6 = ViewCompat.w(textInputLayout.f14228d);
            }
            ViewCompat.n0(this.f3470q, getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.f14228d.getPaddingTop(), i6, textInputLayout.f14228d.getPaddingBottom());
        }
    }

    public final void n() {
        int i6;
        AppCompatTextView appCompatTextView = this.f3470q;
        int visibility = appCompatTextView.getVisibility();
        boolean z9 = false;
        if (this.f3469p == null || this.f3471r) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        if (visibility != i6) {
            q b9 = b();
            if (i6 == 0) {
                z9 = true;
            }
            b9.p(z9);
        }
        k();
        appCompatTextView.setVisibility(i6);
        this.f3455a.q();
    }
}
