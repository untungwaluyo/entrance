package o;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

public abstract class s implements C1474A, w, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Rect f21120a;

    public static int o(ListAdapter listAdapter, Context context, int i6) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        FrameLayout frameLayout = null;
        View view = null;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = listAdapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i11, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i6) {
                return i6;
            }
            if (measuredWidth > i9) {
                i9 = measuredWidth;
            }
        }
        return i9;
    }

    public static boolean w(k kVar) {
        int size = kVar.f21063f.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = kVar.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(m mVar) {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public final boolean m(m mVar) {
        return false;
    }

    public abstract void n(k kVar);

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        h hVar;
        int i9;
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        if (listAdapter instanceof HeaderViewListAdapter) {
            hVar = (h) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        } else {
            hVar = (h) listAdapter;
        }
        k kVar = hVar.f21051a;
        MenuItem menuItem = (MenuItem) listAdapter.getItem(i6);
        if (!(this instanceof e)) {
            i9 = 0;
        } else {
            i9 = 4;
        }
        kVar.q(menuItem, this, i9);
    }

    public abstract void p(View view);

    public abstract void q(boolean z9);

    public abstract void r(int i6);

    public abstract void s(int i6);

    public abstract void t(PopupWindow.OnDismissListener onDismissListener);

    public abstract void u(boolean z9);

    public abstract void v(int i6);

    public final void i(Context context, k kVar) {
    }
}
