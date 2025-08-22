package com.google.android.material.datepicker;

import H0.C0004b;
import H0.W;
import U.b;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;

public final class j extends W {

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f13964a = C.g((Calendar) null);

    /* renamed from: b  reason: collision with root package name */
    public final Calendar f13965b = C.g((Calendar) null);

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f13966c;

    public j(l lVar) {
        this.f13966c = lVar;
    }

    public final void a(Canvas canvas, RecyclerView recyclerView) {
        Object obj;
        int i6;
        int i9;
        if ((recyclerView.getAdapter() instanceof F) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            F f9 = (F) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            l lVar = this.f13966c;
            Iterator it = lVar.f13971X.c().iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                Object obj2 = bVar.f5512a;
                if (!(obj2 == null || (obj = bVar.f5513b) == null)) {
                    long longValue = ((Long) obj2).longValue();
                    Calendar calendar = this.f13964a;
                    calendar.setTimeInMillis(longValue);
                    long longValue2 = ((Long) obj).longValue();
                    Calendar calendar2 = this.f13965b;
                    calendar2.setTimeInMillis(longValue2);
                    int i10 = calendar.get(1) - f9.f13926d.f13972Y.f13936a.f14026c;
                    int i11 = calendar2.get(1) - f9.f13926d.f13972Y.f13936a.f14026c;
                    View q5 = gridLayoutManager.q(i10);
                    View q9 = gridLayoutManager.q(i11);
                    int i12 = gridLayoutManager.f7689F;
                    int i13 = i10 / i12;
                    int i14 = i11 / i12;
                    for (int i15 = i13; i15 <= i14; i15++) {
                        View q10 = gridLayoutManager.q(gridLayoutManager.f7689F * i15);
                        if (q10 != null) {
                            int top = q10.getTop() + ((Rect) ((C0004b) lVar.f13975q0.f13946d).f1620b).top;
                            int bottom = q10.getBottom() - ((Rect) ((C0004b) lVar.f13975q0.f13946d).f1620b).bottom;
                            if (i15 != i13 || q5 == null) {
                                i6 = 0;
                            } else {
                                i6 = (q5.getWidth() / 2) + q5.getLeft();
                            }
                            if (i15 != i14 || q9 == null) {
                                i9 = recyclerView.getWidth();
                            } else {
                                i9 = (q9.getWidth() / 2) + q9.getLeft();
                            }
                            float f10 = (float) i6;
                            canvas.drawRect(f10, (float) top, (float) i9, (float) bottom, (Paint) lVar.f13975q0.f13950h);
                        }
                    }
                }
            }
        }
    }
}
