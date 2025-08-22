package N3;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;
import w3.C1826a;

public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f4264a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4265b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1826a f4266c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ExpandableBehavior f4267d;

    public a(ExpandableBehavior expandableBehavior, View view, int i6, C1826a aVar) {
        this.f4267d = expandableBehavior;
        this.f4264a = view;
        this.f4265b = i6;
        this.f4266c = aVar;
    }

    public final boolean onPreDraw() {
        View view = this.f4264a;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f4267d;
        if (expandableBehavior.f14297a == this.f4265b) {
            C1826a aVar = this.f4266c;
            expandableBehavior.v((View) aVar, view, ((FloatingActionButton) aVar).f14076o.f21756a, false);
        }
        return false;
    }
}
