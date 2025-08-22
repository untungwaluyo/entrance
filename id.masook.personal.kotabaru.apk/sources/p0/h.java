package p0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import n0.C1438h;
import p.R0;

public final class h implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final EditText f21960a;

    /* renamed from: b  reason: collision with root package name */
    public R0 f21961b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21962c = true;

    public h(EditText editText) {
        this.f21960a = editText;
    }

    public static void a(EditText editText, int i6) {
        int i9;
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C1438h a3 = C1438h.a();
            if (editableText == null) {
                i9 = 0;
            } else {
                a3.getClass();
                i9 = editableText.length();
            }
            a3.e(editableText, 0, i9);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        EditText editText = this.f21960a;
        if (!editText.isInEditMode() && this.f21962c && C1438h.f20740k != null && i9 <= i10 && (charSequence instanceof Spannable)) {
            int b9 = C1438h.a().b();
            if (b9 != 0) {
                if (b9 == 1) {
                    C1438h.a().e((Spannable) charSequence, i6, i10 + i6);
                    return;
                } else if (b9 != 3) {
                    return;
                }
            }
            C1438h a3 = C1438h.a();
            if (this.f21961b == null) {
                this.f21961b = new R0(editText);
            }
            a3.f(this.f21961b);
        }
    }

    public final void afterTextChanged(Editable editable) {
    }

    public final void beforeTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
    }
}
