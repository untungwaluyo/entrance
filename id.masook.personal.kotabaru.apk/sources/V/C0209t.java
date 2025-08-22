package V;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
import z4.d;

/* renamed from: V.t  reason: case insensitive filesystem */
public final class C0209t {

    /* renamed from: a  reason: collision with root package name */
    public final C0208s f5880a;

    public C0209t(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f5880a = new r(nestedScrollView);
        } else {
            this.f5880a = new d(13);
        }
    }
}
