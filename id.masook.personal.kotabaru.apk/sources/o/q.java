package o;

import android.view.MenuItem;

public final class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f21116a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f21117b;

    public q(r rVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f21117b = rVar;
        this.f21116a = onMenuItemClickListener;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f21116a.onMenuItemClick(this.f21117b.g(menuItem));
    }
}
