package n0;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import b3.C;
import java.util.stream.IntStream;

public final class v implements Spannable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f20784a = false;

    /* renamed from: b  reason: collision with root package name */
    public Spannable f20785b;

    public v(Spannable spannable) {
        this.f20785b = spannable;
    }

    public final void a() {
        C c9;
        Spannable spannable = this.f20785b;
        if (!this.f20784a) {
            if (Build.VERSION.SDK_INT < 28) {
                c9 = new C(25);
            } else {
                c9 = new C(25);
            }
            if (c9.k(spannable)) {
                this.f20785b = new SpannableString(spannable);
            }
        }
        this.f20784a = true;
    }

    public final char charAt(int i6) {
        return this.f20785b.charAt(i6);
    }

    public final IntStream chars() {
        return this.f20785b.chars();
    }

    public final IntStream codePoints() {
        return this.f20785b.codePoints();
    }

    public final int getSpanEnd(Object obj) {
        return this.f20785b.getSpanEnd(obj);
    }

    public final int getSpanFlags(Object obj) {
        return this.f20785b.getSpanFlags(obj);
    }

    public final int getSpanStart(Object obj) {
        return this.f20785b.getSpanStart(obj);
    }

    public final Object[] getSpans(int i6, int i9, Class cls) {
        return this.f20785b.getSpans(i6, i9, cls);
    }

    public final int length() {
        return this.f20785b.length();
    }

    public final int nextSpanTransition(int i6, int i9, Class cls) {
        return this.f20785b.nextSpanTransition(i6, i9, cls);
    }

    public final void removeSpan(Object obj) {
        a();
        this.f20785b.removeSpan(obj);
    }

    public final void setSpan(Object obj, int i6, int i9, int i10) {
        a();
        this.f20785b.setSpan(obj, i6, i9, i10);
    }

    public final CharSequence subSequence(int i6, int i9) {
        return this.f20785b.subSequence(i6, i9);
    }

    public final String toString() {
        return this.f20785b.toString();
    }
}
