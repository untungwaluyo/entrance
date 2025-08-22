package o;

import android.view.MenuItem;

public final class p implements MenuItem.OnActionExpandListener {

    /* renamed from: a  reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f21114a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f21115b;

    public p(r rVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f21115b = rVar;
        this.f21114a = onActionExpandListener;
    }

    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f21114a.onMenuItemActionCollapse(this.f21115b.g(menuItem));
    }

    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f21114a.onMenuItemActionExpand(this.f21115b.g(menuItem));
    }
}
