package s0;

import android.util.Log;
import android.view.View;
import androidx.lifecycle.C0322v;
import androidx.lifecycle.G;
import java.util.Objects;

/* renamed from: s0.k  reason: case insensitive filesystem */
public final class C1703k implements G {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1705m f23040a;

    public C1703k(C1705m mVar) {
        this.f23040a = mVar;
    }

    public final void a(Object obj) {
        if (((C0322v) obj) != null) {
            C1705m mVar = this.f23040a;
            if (mVar.f23050r0) {
                View S9 = mVar.S();
                if (S9.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                } else if (mVar.v0 != null) {
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Objects.toString(mVar.v0);
                    }
                    mVar.v0.setContentView(S9);
                }
            }
        }
    }
}
