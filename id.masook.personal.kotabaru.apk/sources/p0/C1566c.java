package p0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import n0.C1436f;
import n0.C1438h;

/* renamed from: p0.c  reason: case insensitive filesystem */
public final class C1566c extends C1436f {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f21950a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21951b;

    public C1566c(TextView textView, C1567d dVar) {
        this.f21950a = new WeakReference(textView);
        this.f21951b = new WeakReference(dVar);
    }

    public final void b() {
        InputFilter[] filters;
        int i6;
        TextView textView = (TextView) this.f21950a.get();
        InputFilter inputFilter = (InputFilter) this.f21951b.get();
        if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
            int i9 = 0;
            while (i9 < filters.length) {
                if (filters[i9] != inputFilter) {
                    i9++;
                } else if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C1438h a3 = C1438h.a();
                    if (text == null) {
                        i6 = 0;
                    } else {
                        a3.getClass();
                        i6 = text.length();
                    }
                    CharSequence e9 = a3.e(text, 0, i6);
                    if (text != e9) {
                        int selectionStart = Selection.getSelectionStart(e9);
                        int selectionEnd = Selection.getSelectionEnd(e9);
                        textView.setText(e9);
                        if (e9 instanceof Spannable) {
                            Spannable spannable = (Spannable) e9;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
