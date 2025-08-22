package d0;

import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0321u;
import androidx.lifecycle.H;
import java.lang.ref.WeakReference;

public final class f implements C0321u {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f15538a;

    public f(g gVar) {
        this.f15538a = new WeakReference(gVar);
    }

    @H(C0315n.ON_START)
    public void onStart() {
        g gVar = (g) this.f15538a.get();
        if (gVar != null) {
            gVar.x();
        }
    }
}
