package o;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import n.C1425b;

public final class o extends FrameLayout implements C1425b {

    /* renamed from: a  reason: collision with root package name */
    public final CollapsibleActionView f21113a;

    public o(View view) {
        super(view.getContext());
        this.f21113a = (CollapsibleActionView) view;
        addView(view);
    }

    public final void b() {
        this.f21113a.onActionViewExpanded();
    }

    public final void e() {
        this.f21113a.onActionViewCollapsed();
    }
}
