package n0;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

public final class q implements TextWatcher, SpanWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final Object f20771a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f20772b = new AtomicInteger(0);

    public q(Object obj) {
        this.f20771a = obj;
    }

    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f20771a).afterTextChanged(editable);
    }

    public final void beforeTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        ((TextWatcher) this.f20771a).beforeTextChanged(charSequence, i6, i9, i10);
    }

    public final void onSpanAdded(Spannable spannable, Object obj, int i6, int i9) {
        if (this.f20772b.get() <= 0 || !(obj instanceof t)) {
            ((SpanWatcher) this.f20771a).onSpanAdded(spannable, obj, i6, i9);
        }
    }

    public final void onSpanChanged(Spannable spannable, Object obj, int i6, int i9, int i10, int i11) {
        int i12;
        int i13;
        if (this.f20772b.get() <= 0 || !(obj instanceof t)) {
            if (Build.VERSION.SDK_INT < 28) {
                if (i6 > i9) {
                    i6 = 0;
                }
                if (i10 > i11) {
                    i13 = i6;
                    i12 = 0;
                    ((SpanWatcher) this.f20771a).onSpanChanged(spannable, obj, i13, i9, i12, i11);
                }
            }
            i13 = i6;
            i12 = i10;
            ((SpanWatcher) this.f20771a).onSpanChanged(spannable, obj, i13, i9, i12, i11);
        }
    }

    public final void onSpanRemoved(Spannable spannable, Object obj, int i6, int i9) {
        if (this.f20772b.get() <= 0 || !(obj instanceof t)) {
            ((SpanWatcher) this.f20771a).onSpanRemoved(spannable, obj, i6, i9);
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        ((TextWatcher) this.f20771a).onTextChanged(charSequence, i6, i9, i10);
    }
}
