package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import h.C1014a;
import h0.C1015a;
import k4.u0;

public final class AppCompatEmojiTextHelper {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f6958a;

    /* renamed from: b  reason: collision with root package name */
    public final C1015a f6959b;

    public AppCompatEmojiTextHelper(TextView textView) {
        this.f6958a = textView;
        this.f6959b = new C1015a(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((u0) this.f6959b.f16829a).j(inputFilterArr);
    }

    /* JADX INFO: finally extract failed */
    public final void b(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f6958a.getContext().obtainStyledAttributes(attributeSet, C1014a.f16813i, i6, 0);
        try {
            boolean z9 = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z9 = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            d(z9);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z9) {
        ((u0) this.f6959b.f16829a).A(z9);
    }

    public final void d(boolean z9) {
        ((u0) this.f6959b.f16829a).D(z9);
    }
}
