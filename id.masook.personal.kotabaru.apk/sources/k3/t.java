package K3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.google.android.material.textfield.TextInputLayout;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import l1.C1393f;

public final class t {

    /* renamed from: A  reason: collision with root package name */
    public ColorStateList f3486A;

    /* renamed from: B  reason: collision with root package name */
    public Typeface f3487B;

    /* renamed from: a  reason: collision with root package name */
    public final int f3488a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3489b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3490c;

    /* renamed from: d  reason: collision with root package name */
    public final TimeInterpolator f3491d;

    /* renamed from: e  reason: collision with root package name */
    public final TimeInterpolator f3492e;

    /* renamed from: f  reason: collision with root package name */
    public final TimeInterpolator f3493f;

    /* renamed from: g  reason: collision with root package name */
    public final Context f3494g;

    /* renamed from: h  reason: collision with root package name */
    public final TextInputLayout f3495h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f3496i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public FrameLayout f3497k;

    /* renamed from: l  reason: collision with root package name */
    public AnimatorSet f3498l;

    /* renamed from: m  reason: collision with root package name */
    public final float f3499m;

    /* renamed from: n  reason: collision with root package name */
    public int f3500n;

    /* renamed from: o  reason: collision with root package name */
    public int f3501o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f3502p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3503q;

    /* renamed from: r  reason: collision with root package name */
    public AppCompatTextView f3504r;

    /* renamed from: s  reason: collision with root package name */
    public CharSequence f3505s;

    /* renamed from: t  reason: collision with root package name */
    public int f3506t;

    /* renamed from: u  reason: collision with root package name */
    public int f3507u;

    /* renamed from: v  reason: collision with root package name */
    public ColorStateList f3508v;

    /* renamed from: w  reason: collision with root package name */
    public CharSequence f3509w;
    public boolean x;

    /* renamed from: y  reason: collision with root package name */
    public AppCompatTextView f3510y;

    /* renamed from: z  reason: collision with root package name */
    public int f3511z;

    public t(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f3494g = context;
        this.f3495h = textInputLayout;
        this.f3499m = (float) context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f3488a = C1393f.t(context, R.attr.motionDurationShort4, 217);
        this.f3489b = C1393f.t(context, R.attr.motionDurationMedium4, 167);
        this.f3490c = C1393f.t(context, R.attr.motionDurationShort4, 167);
        this.f3491d = C1393f.u(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, C1041a.f16921d);
        LinearInterpolator linearInterpolator = C1041a.f16918a;
        this.f3492e = C1393f.u(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f3493f = C1393f.u(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(AppCompatTextView appCompatTextView, int i6) {
        if (this.f3496i == null && this.f3497k == null) {
            Context context = this.f3494g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f3496i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f3496i;
            TextInputLayout textInputLayout = this.f3495h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f3497k = new FrameLayout(context);
            this.f3496i.addView(this.f3497k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i6 == 0 || i6 == 1) {
            this.f3497k.setVisibility(0);
            this.f3497k.addView(appCompatTextView);
        } else {
            this.f3496i.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f3496i.setVisibility(0);
        this.j++;
    }

    public final void b() {
        if (this.f3496i != null) {
            TextInputLayout textInputLayout = this.f3495h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f3494g;
                boolean s3 = d.s(context);
                LinearLayout linearLayout = this.f3496i;
                int x9 = ViewCompat.x(editText);
                if (s3) {
                    x9 = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (s3) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int w7 = ViewCompat.w(editText);
                if (s3) {
                    w7 = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                ViewCompat.n0(linearLayout, x9, dimensionPixelSize, w7, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f3498l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z9, AppCompatTextView appCompatTextView, int i6, int i9, int i10) {
        boolean z10;
        float f9;
        long j5;
        TimeInterpolator timeInterpolator;
        if (appCompatTextView != null && z9) {
            if (i6 == i10 || i6 == i9) {
                if (i10 == i6) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(appCompatTextView, View.ALPHA, new float[]{f9});
                int i11 = this.f3490c;
                if (z10) {
                    j5 = (long) this.f3489b;
                } else {
                    j5 = (long) i11;
                }
                ofFloat.setDuration(j5);
                if (z10) {
                    timeInterpolator = this.f3492e;
                } else {
                    timeInterpolator = this.f3493f;
                }
                ofFloat.setInterpolator(timeInterpolator);
                if (i6 == i10 && i9 != 0) {
                    ofFloat.setStartDelay((long) i11);
                }
                arrayList.add(ofFloat);
                if (i10 == i6 && i9 != 0) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(appCompatTextView, View.TRANSLATION_Y, new float[]{-this.f3499m, 0.0f});
                    ofFloat2.setDuration((long) this.f3488a);
                    ofFloat2.setInterpolator(this.f3491d);
                    ofFloat2.setStartDelay((long) i11);
                    arrayList.add(ofFloat2);
                }
            }
        }
    }

    public final TextView e(int i6) {
        if (i6 == 1) {
            return this.f3504r;
        }
        if (i6 != 2) {
            return null;
        }
        return this.f3510y;
    }

    public final void f() {
        this.f3502p = null;
        c();
        if (this.f3500n == 1) {
            if (!this.x || TextUtils.isEmpty(this.f3509w)) {
                this.f3501o = 0;
            } else {
                this.f3501o = 2;
            }
        }
        i(this.f3500n, this.f3501o, h(this.f3504r, ""));
    }

    public final void g(AppCompatTextView appCompatTextView, int i6) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f3496i;
        if (linearLayout != null) {
            if ((i6 == 0 || i6 == 1) && (frameLayout = this.f3497k) != null) {
                frameLayout.removeView(appCompatTextView);
            } else {
                linearLayout.removeView(appCompatTextView);
            }
            int i9 = this.j - 1;
            this.j = i9;
            LinearLayout linearLayout2 = this.f3496i;
            if (i9 == 0) {
                linearLayout2.setVisibility(8);
            }
        }
    }

    public final boolean h(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f3495h;
        if (!ViewCompat.I(textInputLayout) || !textInputLayout.isEnabled() || (this.f3501o == this.f3500n && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence))) {
            return false;
        }
        return true;
    }

    public final void i(int i6, int i9, boolean z9) {
        TextView e9;
        TextView e10;
        int i10 = i6;
        int i11 = i9;
        boolean z10 = z9;
        if (i10 != i11) {
            if (z10) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.f3498l = animatorSet;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = arrayList;
                int i12 = i6;
                int i13 = i9;
                d(arrayList2, this.x, this.f3510y, 2, i12, i13);
                d(arrayList2, this.f3503q, this.f3504r, 1, i12, i13);
                c.k(animatorSet, arrayList);
                animatorSet.addListener(new r(this, i9, e(i6), i6, e(i11)));
                animatorSet.start();
            } else if (i10 != i11) {
                if (!(i11 == 0 || (e10 = e(i11)) == null)) {
                    e10.setVisibility(0);
                    e10.setAlpha(1.0f);
                }
                if (!(i10 == 0 || (e9 = e(i6)) == null)) {
                    e9.setVisibility(4);
                    if (i10 == 1) {
                        e9.setText((CharSequence) null);
                    }
                }
                this.f3500n = i11;
            }
            TextInputLayout textInputLayout = this.f3495h;
            textInputLayout.r();
            textInputLayout.u(z10, false);
            textInputLayout.x();
        }
    }
}
