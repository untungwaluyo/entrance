package K3;

import A3.u;
import B6.a;
import G3.f;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.textfield.TextInputLayout;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import l1.C1393f;
import w.C1807a;

public final class k extends q {

    /* renamed from: e  reason: collision with root package name */
    public final int f3434e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3435f;

    /* renamed from: g  reason: collision with root package name */
    public final TimeInterpolator f3436g;

    /* renamed from: h  reason: collision with root package name */
    public AutoCompleteTextView f3437h;

    /* renamed from: i  reason: collision with root package name */
    public final a f3438i = new a(this, 9);
    public final C0117a j = new C0117a(this, 1);

    /* renamed from: k  reason: collision with root package name */
    public final C0.a f3439k = new C0.a(this, 5);

    /* renamed from: l  reason: collision with root package name */
    public boolean f3440l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3441m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f3442n;

    /* renamed from: o  reason: collision with root package name */
    public long f3443o = Long.MAX_VALUE;

    /* renamed from: p  reason: collision with root package name */
    public AccessibilityManager f3444p;

    /* renamed from: q  reason: collision with root package name */
    public ValueAnimator f3445q;

    /* renamed from: r  reason: collision with root package name */
    public ValueAnimator f3446r;

    public k(p pVar) {
        super(pVar);
        this.f3435f = C1393f.t(pVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f3434e = C1393f.t(pVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f3436g = C1393f.u(pVar.getContext(), R.attr.motionEasingLinearInterpolator, C1041a.f16918a);
    }

    public final void a() {
        if (this.f3444p.isTouchExplorationEnabled() && C1807a.p(this.f3437h) && !this.f3479d.hasFocus()) {
            this.f3437h.dismissDropDown();
        }
        this.f3437h.post(new u((Object) this, 7));
    }

    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    public final View.OnClickListener f() {
        return this.f3438i;
    }

    public final C0.a h() {
        return this.f3439k;
    }

    public final boolean i(int i6) {
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        return this.f3440l;
    }

    public final boolean l() {
        return this.f3442n;
    }

    public final void m(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            this.f3437h = autoCompleteTextView;
            autoCompleteTextView.setOnTouchListener(new i(this));
            this.f3437h.setOnDismissListener(new j(this));
            this.f3437h.setThreshold(0);
            TextInputLayout textInputLayout = this.f3476a;
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!C1807a.p(editText) && this.f3444p.isTouchExplorationEnabled()) {
                ViewCompat.j0(this.f3479d, 2);
            }
            textInputLayout.setEndIconVisible(true);
            return;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public final void n(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (!C1807a.p(this.f3437h)) {
            accessibilityNodeInfoCompat.b0(Spinner.class.getName());
        }
        if (accessibilityNodeInfoCompat.M()) {
            accessibilityNodeInfoCompat.m0((CharSequence) null);
        }
    }

    public final void o(AccessibilityEvent accessibilityEvent) {
        boolean z9;
        if (this.f3444p.isEnabled() && !C1807a.p(this.f3437h)) {
            if ((accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f3442n && !this.f3437h.isPopupShowing()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (accessibilityEvent.getEventType() == 1 || z9) {
                u();
                this.f3441m = true;
                this.f3443o = System.currentTimeMillis();
            }
        }
    }

    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        TimeInterpolator timeInterpolator = this.f3436g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration((long) this.f3435f);
        ofFloat.addUpdateListener(new A3.a((Object) this, 1));
        this.f3446r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration((long) this.f3434e);
        ofFloat2.addUpdateListener(new A3.a((Object) this, 1));
        this.f3445q = ofFloat2;
        ofFloat2.addListener(new f((Object) this, 2));
        this.f3444p = (AccessibilityManager) this.f3478c.getSystemService("accessibility");
    }

    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f3437h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener((View.OnTouchListener) null);
            this.f3437h.setOnDismissListener((AutoCompleteTextView.OnDismissListener) null);
        }
    }

    public final void t(boolean z9) {
        if (this.f3442n != z9) {
            this.f3442n = z9;
            this.f3446r.cancel();
            this.f3445q.start();
        }
    }

    public final void u() {
        boolean z9;
        if (this.f3437h != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.f3443o;
            if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                this.f3441m = false;
            }
            if (!this.f3441m) {
                t(!this.f3442n);
                if (this.f3442n) {
                    this.f3437h.requestFocus();
                    this.f3437h.showDropDown();
                    return;
                }
                this.f3437h.dismissDropDown();
                return;
            }
            this.f3441m = false;
        }
    }
}
