package i;

import android.view.View;
import android.widget.AbsListView;

/* renamed from: i.b  reason: case insensitive filesystem */
public final class C1075b implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f17282a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f17283b;

    public C1075b(View view, View view2) {
        this.f17282a = view;
        this.f17283b = view2;
    }

    public final void onScroll(AbsListView absListView, int i6, int i9, int i10) {
        C1079f.a(absListView, this.f17282a, this.f17283b);
    }

    public final void onScrollStateChanged(AbsListView absListView, int i6) {
    }
}
