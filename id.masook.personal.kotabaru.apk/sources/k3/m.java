package K3;

import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f3448a;

    public m(p pVar) {
        this.f3448a = pVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        p pVar = this.f3448a;
        if (pVar.f3472s != textInputLayout.getEditText()) {
            EditText editText = pVar.f3472s;
            l lVar = pVar.f3475v;
            if (editText != null) {
                editText.removeTextChangedListener(lVar);
                if (pVar.f3472s.getOnFocusChangeListener() == pVar.b().e()) {
                    pVar.f3472s.setOnFocusChangeListener((View.OnFocusChangeListener) null);
                }
            }
            EditText editText2 = textInputLayout.getEditText();
            pVar.f3472s = editText2;
            if (editText2 != null) {
                editText2.addTextChangedListener(lVar);
            }
            pVar.b().m(pVar.f3472s);
            pVar.j(pVar.b());
        }
    }
}
