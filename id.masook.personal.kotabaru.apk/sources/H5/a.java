package H5;

import android.content.Context;
import android.view.View;

public final class a extends View {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1997a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, int i6) {
        super(context);
        this.f1997a = i6;
    }

    public int getWindowSystemUiVisibility() {
        switch (this.f1997a) {
            case 1:
                return 0;
            default:
                return super.getWindowSystemUiVisibility();
        }
    }
}
