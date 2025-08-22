package K3;

import A3.u;
import B6.a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import l1.C1393f;

public final class d extends q {

    /* renamed from: e  reason: collision with root package name */
    public final int f3421e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3422f;

    /* renamed from: g  reason: collision with root package name */
    public final TimeInterpolator f3423g;

    /* renamed from: h  reason: collision with root package name */
    public final TimeInterpolator f3424h;

    /* renamed from: i  reason: collision with root package name */
    public EditText f3425i;
    public final a j = new a(this, 8);

    /* renamed from: k  reason: collision with root package name */
    public final C0117a f3426k = new C0117a(this, 0);

    /* renamed from: l  reason: collision with root package name */
    public AnimatorSet f3427l;

    /* renamed from: m  reason: collision with root package name */
    public ValueAnimator f3428m;

    public d(p pVar) {
        super(pVar);
        this.f3421e = C1393f.t(pVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f3422f = C1393f.t(pVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f3423g = C1393f.u(pVar.getContext(), R.attr.motionEasingLinearInterpolator, C1041a.f16918a);
        this.f3424h = C1393f.u(pVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, C1041a.f16921d);
    }

    public final void a() {
        if (this.f3477b.f3469p == null) {
            t(u());
        }
    }

    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    public final View.OnFocusChangeListener e() {
        return this.f3426k;
    }

    public final View.OnClickListener f() {
        return this.j;
    }

    public final View.OnFocusChangeListener g() {
        return this.f3426k;
    }

    public final void m(EditText editText) {
        this.f3425i = editText;
        this.f3476a.setEndIconVisible(u());
    }

    public final void p(boolean z9) {
        if (this.f3477b.f3469p != null) {
            t(z9);
        }
    }

    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.8f, 1.0f});
        ofFloat.setInterpolator(this.f3424h);
        ofFloat.setDuration((long) this.f3422f);
        ofFloat.addUpdateListener(new C0118b(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        TimeInterpolator timeInterpolator = this.f3423g;
        ofFloat2.setInterpolator(timeInterpolator);
        int i6 = this.f3421e;
        ofFloat2.setDuration((long) i6);
        ofFloat2.addUpdateListener(new C0118b(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f3427l = animatorSet;
        animatorSet.playTogether(new Animator[]{ofFloat, ofFloat2});
        this.f3427l.addListener(new c(this, 0));
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat3.setInterpolator(timeInterpolator);
        ofFloat3.setDuration((long) i6);
        ofFloat3.addUpdateListener(new C0118b(this, 0));
        this.f3428m = ofFloat3;
        ofFloat3.addListener(new c(this, 1));
    }

    public final void s() {
        EditText editText = this.f3425i;
        if (editText != null) {
            editText.post(new u((Object) this, 6));
        }
    }

    public final void t(boolean z9) {
        boolean z10;
        if (this.f3477b.d() == z9) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 && !this.f3427l.isRunning()) {
            this.f3428m.cancel();
            this.f3427l.start();
            if (z10) {
                this.f3427l.end();
            }
        } else if (!z9) {
            this.f3427l.cancel();
            this.f3428m.start();
            if (z10) {
                this.f3428m.end();
            }
        }
    }

    public final boolean u() {
        EditText editText = this.f3425i;
        if (editText == null || ((!editText.hasFocus() && !this.f3479d.hasFocus()) || this.f3425i.getText().length() <= 0)) {
            return false;
        }
        return true;
    }
}
