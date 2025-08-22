package K3;

import C0.a;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public final TextInputLayout f3476a;

    /* renamed from: b  reason: collision with root package name */
    public final p f3477b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f3478c;

    /* renamed from: d  reason: collision with root package name */
    public final CheckableImageButton f3479d;

    public q(p pVar) {
        this.f3476a = pVar.f3455a;
        this.f3477b = pVar;
        this.f3478c = pVar.getContext();
        this.f3479d = pVar.f3461g;
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public a h() {
        return null;
    }

    public boolean i(int i6) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof k;
    }

    public boolean l() {
        return false;
    }

    public final void q() {
        this.f3477b.f(false);
    }

    public void a() {
    }

    public void b() {
    }

    public void r() {
    }

    public void s() {
    }

    public void m(EditText editText) {
    }

    public void n(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z9) {
    }
}
