package K3;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import com.google.android.material.textfield.TextInputLayout;

public final class y implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public int f3534a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f3535b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f3536c;

    public y(TextInputLayout textInputLayout, EditText editText) {
        this.f3536c = textInputLayout;
        this.f3535b = editText;
        this.f3534a = editText.getLineCount();
    }

    public final void afterTextChanged(Editable editable) {
        int i6;
        TextInputLayout textInputLayout = this.f3536c;
        textInputLayout.u(!textInputLayout.f14217P0, false);
        if (textInputLayout.f14234k) {
            textInputLayout.n(editable);
        }
        if (textInputLayout.f14245s) {
            textInputLayout.v(editable);
        }
        EditText editText = this.f3535b;
        int lineCount = editText.getLineCount();
        int i9 = this.f3534a;
        if (lineCount != i9) {
            if (lineCount < i9 && ViewCompat.t(editText) != (i6 = textInputLayout.f14203I0)) {
                editText.setMinimumHeight(i6);
            }
            this.f3534a = lineCount;
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
    }
}
