package W1;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

public final class e implements f {

    /* renamed from: a  reason: collision with root package name */
    public final Set f6161a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f6162b;

    public final void m(FragmentActivity fragmentActivity) {
        if (!this.f6162b && this.f6161a.add(fragmentActivity)) {
            View decorView = fragmentActivity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new d(this, decorView));
        }
    }
}
