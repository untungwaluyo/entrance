package K3;

import B8.g;
import android.view.View;
import com.google.android.material.internal.CheckableImageButton;

public final class e extends q {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3429e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(p pVar, int i6) {
        super(pVar);
        this.f3429e = i6;
    }

    public void r() {
        switch (this.f3429e) {
            case 0:
                p pVar = this.f3477b;
                pVar.f3468o = null;
                CheckableImageButton checkableImageButton = pVar.f3461g;
                checkableImageButton.setOnLongClickListener((View.OnLongClickListener) null);
                g.s(checkableImageButton, (View.OnLongClickListener) null);
                return;
            default:
                return;
        }
    }
}
