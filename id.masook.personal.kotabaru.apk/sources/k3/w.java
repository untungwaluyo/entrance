package K3;

import B6.a;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import id.masook.personal.kotabaru.R;

public final class w extends q {

    /* renamed from: e  reason: collision with root package name */
    public final int f3522e = R.drawable.design_password_eye;

    /* renamed from: f  reason: collision with root package name */
    public EditText f3523f;

    /* renamed from: g  reason: collision with root package name */
    public final a f3524g = new a(this, 10);

    public w(p pVar, int i6) {
        super(pVar);
        if (i6 != 0) {
            this.f3522e = i6;
        }
    }

    public final void b() {
        q();
    }

    public final int c() {
        return R.string.password_toggle_content_description;
    }

    public final int d() {
        return this.f3522e;
    }

    public final View.OnClickListener f() {
        return this.f3524g;
    }

    public final boolean k() {
        return true;
    }

    public final boolean l() {
        boolean z9;
        EditText editText = this.f3523f;
        if (editText == null || !(editText.getTransformationMethod() instanceof PasswordTransformationMethod)) {
            z9 = false;
        } else {
            z9 = true;
        }
        return !z9;
    }

    public final void m(EditText editText) {
        this.f3523f = editText;
        q();
    }

    public final void r() {
        EditText editText = this.f3523f;
        if (editText == null) {
            return;
        }
        if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
            this.f3523f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final void s() {
        EditText editText = this.f3523f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
