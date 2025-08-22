package K3;

import K.e;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* renamed from: K3.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0117a implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3415a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f3416b;

    public /* synthetic */ C0117a(Object obj, int i6) {
        this.f3415a = i6;
        this.f3416b = obj;
    }

    public final void onFocusChange(View view, boolean z9) {
        switch (this.f3415a) {
            case 0:
                d dVar = (d) this.f3416b;
                dVar.t(dVar.u());
                return;
            case 1:
                k kVar = (k) this.f3416b;
                kVar.f3440l = z9;
                kVar.q();
                if (!z9) {
                    kVar.t(false);
                    kVar.f3441m = false;
                    return;
                }
                return;
            default:
                EditText[] editTextArr = (EditText[]) this.f3416b;
                int length = editTextArr.length;
                int i6 = 0;
                while (i6 < length) {
                    if (!editTextArr[i6].hasFocus()) {
                        i6++;
                    } else {
                        return;
                    }
                }
                InputMethodManager inputMethodManager = (InputMethodManager) e.i(view.getContext(), InputMethodManager.class);
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                return;
        }
    }
}
