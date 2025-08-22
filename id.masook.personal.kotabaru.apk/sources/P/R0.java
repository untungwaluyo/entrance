package p;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import n0.C1436f;
import p0.h;

public final class R0 extends C1436f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f21719a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21720b;

    public R0(EditText editText) {
        this.f21720b = new WeakReference(editText);
    }

    public void a() {
        switch (this.f21719a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f21720b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void b() {
        switch (this.f21719a) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) this.f21720b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                    return;
                }
                return;
            default:
                h.a((EditText) this.f21720b.get(), 1);
                return;
        }
    }

    public R0(SwitchCompat switchCompat) {
        this.f21720b = new WeakReference(switchCompat);
    }
}
