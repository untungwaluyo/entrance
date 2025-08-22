package K3;

import android.widget.AutoCompleteTextView;

public final /* synthetic */ class j implements AutoCompleteTextView.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f3433a;

    public /* synthetic */ j(k kVar) {
        this.f3433a = kVar;
    }

    public final void onDismiss() {
        k kVar = this.f3433a;
        kVar.f3441m = true;
        kVar.f3443o = System.currentTimeMillis();
        kVar.t(false);
    }
}
