package androidx.core.app;

import V.C0199i;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.C0324x;
import androidx.lifecycle.K;
import androidx.lifecycle.M;
import com.google.android.gms.internal.measurement.J1;
import kotlin.jvm.internal.k;

public class ComponentActivity extends Activity implements C0322v, C0199i {

    /* renamed from: a  reason: collision with root package name */
    public final C0324x f7199a = new C0324x(this);

    public final boolean d(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        k.e(decorView, "window.decorView");
        if (J1.e(decorView, keyEvent)) {
            return true;
        }
        return J1.f(this, decorView, this, keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        k.f(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        k.e(decorView, "window.decorView");
        if (J1.e(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public C0324x h() {
        return this.f7199a;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i6 = M.f7572b;
        K.b(this);
    }

    public void onSaveInstanceState(Bundle bundle) {
        k.f(bundle, "outState");
        this.f7199a.g();
        super.onSaveInstanceState(bundle);
    }
}
