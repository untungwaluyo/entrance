package i5;

import android.view.ViewTreeObserver;
import com.microsoft.clarity.g.C0741s;
import com.microsoft.clarity.models.viewhierarchy.ViewNode;
import java.lang.ref.WeakReference;

public final /* synthetic */ class c implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f17447a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0741s f17448b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewNode f17449c;

    public /* synthetic */ c(WeakReference weakReference, C0741s sVar, ViewNode viewNode) {
        this.f17447a = weakReference;
        this.f17448b = sVar;
        this.f17449c = viewNode;
    }

    public final void onDraw() {
        C0741s.a(this.f17447a, this.f17448b, this.f17449c);
    }
}
