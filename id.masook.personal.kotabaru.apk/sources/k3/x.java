package K3;

import B8.g;
import D3.c;
import Y.k;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import y3.D;

public final class x extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f3525a;

    /* renamed from: b  reason: collision with root package name */
    public final AppCompatTextView f3526b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f3527c;

    /* renamed from: d  reason: collision with root package name */
    public final CheckableImageButton f3528d;

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f3529e;

    /* renamed from: f  reason: collision with root package name */
    public PorterDuff.Mode f3530f;

    /* renamed from: g  reason: collision with root package name */
    public int f3531g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView.ScaleType f3532h;

    /* renamed from: i  reason: collision with root package name */
    public View.OnLongClickListener f3533i;
    public boolean j;

    public x(TextInputLayout textInputLayout, V v9) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f3525a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, this, false);
        this.f3528d = checkableImageButton;
        if (Build.VERSION.SDK_INT <= 22) {
            checkableImageButton.setBackground(c.b(checkableImageButton.getContext(), (int) D.e(checkableImageButton.getContext(), 4)));
        }
        CharSequence charSequence = null;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
        this.f3526b = appCompatTextView;
        if (d.s(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f3533i;
        checkableImageButton.setOnClickListener((View.OnClickListener) null);
        g.s(checkableImageButton, onLongClickListener);
        this.f3533i = null;
        checkableImageButton.setOnLongClickListener((View.OnLongClickListener) null);
        g.s(checkableImageButton, (View.OnLongClickListener) null);
        TypedArray typedArray = (TypedArray) v9.f16483c;
        if (typedArray.hasValue(69)) {
            this.f3529e = d.k(getContext(), v9, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f3530f = D.j(typedArray.getInt(70, -1), (PorterDuff.Mode) null);
        }
        if (typedArray.hasValue(66)) {
            b(v9.Q(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize >= 0) {
            if (dimensionPixelSize != this.f3531g) {
                this.f3531g = dimensionPixelSize;
                checkableImageButton.setMinimumWidth(dimensionPixelSize);
                checkableImageButton.setMinimumHeight(dimensionPixelSize);
            }
            if (typedArray.hasValue(68)) {
                ImageView.ScaleType d9 = g.d(typedArray.getInt(68, -1));
                this.f3532h = d9;
                checkableImageButton.setScaleType(d9);
            }
            appCompatTextView.setVisibility(8);
            appCompatTextView.setId(R.id.textinput_prefix_text);
            appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            ViewCompat.d0(appCompatTextView, 1);
            k.o(appCompatTextView, typedArray.getResourceId(60, 0));
            if (typedArray.hasValue(61)) {
                appCompatTextView.setTextColor(v9.P(61));
            }
            CharSequence text2 = typedArray.getText(59);
            this.f3527c = !TextUtils.isEmpty(text2) ? text2 : charSequence;
            appCompatTextView.setText(text2);
            e();
            addView(checkableImageButton);
            addView(appCompatTextView);
            return;
        }
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    public final int a() {
        int i6;
        CheckableImageButton checkableImageButton = this.f3528d;
        if (checkableImageButton.getVisibility() == 0) {
            i6 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            i6 = 0;
        }
        return ViewCompat.x(this.f3526b) + ViewCompat.x(this) + i6;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f3528d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f3529e;
            PorterDuff.Mode mode = this.f3530f;
            TextInputLayout textInputLayout = this.f3525a;
            g.b(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            g.q(textInputLayout, checkableImageButton, this.f3529e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f3533i;
        checkableImageButton.setOnClickListener((View.OnClickListener) null);
        g.s(checkableImageButton, onLongClickListener);
        this.f3533i = null;
        checkableImageButton.setOnLongClickListener((View.OnLongClickListener) null);
        g.s(checkableImageButton, (View.OnLongClickListener) null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription((CharSequence) null);
        }
    }

    public final void c(boolean z9) {
        boolean z10;
        CheckableImageButton checkableImageButton = this.f3528d;
        int i6 = 0;
        if (checkableImageButton.getVisibility() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 != z9) {
            if (!z9) {
                i6 = 8;
            }
            checkableImageButton.setVisibility(i6);
            d();
            e();
        }
    }

    public final void d() {
        int i6;
        EditText editText = this.f3525a.f14228d;
        if (editText != null) {
            if (this.f3528d.getVisibility() == 0) {
                i6 = 0;
            } else {
                i6 = ViewCompat.x(editText);
            }
            ViewCompat.n0(this.f3526b, i6, editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
        }
    }

    public final void e() {
        int i6;
        int i9 = 8;
        if (this.f3527c == null || this.j) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        if (this.f3528d.getVisibility() == 0 || i6 == 0) {
            i9 = 0;
        }
        setVisibility(i9);
        this.f3526b.setVisibility(i6);
        this.f3525a.q();
    }

    public final void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
        d();
    }
}
