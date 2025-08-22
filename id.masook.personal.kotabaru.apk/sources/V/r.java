package V;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

public final class r implements C0208s {

    /* renamed from: a  reason: collision with root package name */
    public final ScrollFeedbackProvider f5879a;

    public r(NestedScrollView nestedScrollView) {
        this.f5879a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    public final void b(int i6, int i9, boolean z9, int i10) {
        this.f5879a.onScrollLimit(i6, i9, i10, z9);
    }

    public final void d(int i6, int i9, int i10, int i11) {
        this.f5879a.onScrollProgress(i6, i9, i10, i11);
    }
}
