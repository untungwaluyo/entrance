package p;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import o.h;
import o.k;
import o.m;

/* renamed from: p.z0  reason: case insensitive filesystem */
public final class C1563z0 extends C1536l0 {

    /* renamed from: m  reason: collision with root package name */
    public final int f21941m;

    /* renamed from: n  reason: collision with root package name */
    public final int f21942n;

    /* renamed from: o  reason: collision with root package name */
    public C1557w0 f21943o;

    /* renamed from: p  reason: collision with root package name */
    public m f21944p;

    public C1563z0(Context context, boolean z9) {
        super(context, z9);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f21941m = 21;
            this.f21942n = 22;
            return;
        }
        this.f21941m = 22;
        this.f21942n = 21;
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int i6;
        h hVar;
        m mVar;
        int pointToPosition;
        int i9;
        if (this.f21943o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i6 = headerViewListAdapter.getHeadersCount();
                hVar = (h) headerViewListAdapter.getWrappedAdapter();
            } else {
                hVar = (h) adapter;
                i6 = 0;
            }
            if (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i9 = pointToPosition - i6) < 0 || i9 >= hVar.getCount()) {
                mVar = null;
            } else {
                mVar = hVar.getItem(i9);
            }
            m mVar2 = this.f21944p;
            if (mVar2 != mVar) {
                k kVar = hVar.f21051a;
                if (mVar2 != null) {
                    this.f21943o.o(kVar, mVar2);
                }
                this.f21944p = mVar;
                if (mVar != null) {
                    this.f21943o.d(kVar, mVar);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        h hVar;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i6 == this.f21941m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        } else if (listMenuItemView == null || i6 != this.f21942n) {
            return super.onKeyDown(i6, keyEvent);
        } else {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                hVar = (h) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            } else {
                hVar = (h) adapter;
            }
            hVar.f21051a.c(false);
            return true;
        }
    }

    public void setHoverListener(C1557w0 w0Var) {
        this.f21943o = w0Var;
    }

    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
