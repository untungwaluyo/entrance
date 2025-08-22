package p;

import androidx.appcompat.widget.AppCompatSpinner;
import o.C1474A;

public final class B extends C1542o0 {
    public final /* synthetic */ G j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f21651k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, G g5) {
        super(appCompatSpinner2);
        this.f21651k = appCompatSpinner;
        this.j = g5;
    }

    public final C1474A b() {
        return this.j;
    }

    public final boolean c() {
        AppCompatSpinner appCompatSpinner = this.f21651k;
        if (appCompatSpinner.getInternalPopup().a()) {
            return true;
        }
        appCompatSpinner.f6972f.l(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
        return true;
    }
}
