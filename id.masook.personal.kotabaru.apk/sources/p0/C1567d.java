package p0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import n0.C1438h;

/* renamed from: p0.d  reason: case insensitive filesystem */
public final class C1567d implements InputFilter {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f21952a;

    /* renamed from: b  reason: collision with root package name */
    public C1566c f21953b;

    public C1567d(TextView textView) {
        this.f21952a = textView;
    }

    public final CharSequence filter(CharSequence charSequence, int i6, int i9, Spanned spanned, int i10, int i11) {
        TextView textView = this.f21952a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b9 = C1438h.a().b();
        if (b9 != 0) {
            if (b9 != 1) {
                if (b9 != 3) {
                    return charSequence;
                }
            } else if ((i11 == 0 && i10 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                return charSequence;
            } else {
                if (!(i6 == 0 && i9 == charSequence.length())) {
                    charSequence = charSequence.subSequence(i6, i9);
                }
                return C1438h.a().e(charSequence, 0, charSequence.length());
            }
        }
        C1438h a3 = C1438h.a();
        if (this.f21953b == null) {
            this.f21953b = new C1566c(textView, this);
        }
        a3.f(this.f21953b);
        return charSequence;
    }
}
