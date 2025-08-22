package com.google.android.material.datepicker;

import U.b;
import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import y1.C1868e;

public final class u implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f14038a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f14039b;

    public u(w wVar, MaterialCalendarGridView materialCalendarGridView) {
        this.f14039b = wVar;
        this.f14038a = materialCalendarGridView;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f14038a;
        t a3 = materialCalendarGridView.a();
        if (i6 >= a3.a() && i6 <= a3.c()) {
            C1868e eVar = this.f14039b.f14044f;
            Long b9 = materialCalendarGridView.a().getItem(i6);
            long longValue = b9.longValue();
            l lVar = (l) eVar.f24377b;
            if (longValue >= lVar.f13972Y.f13938c.f13953a) {
                z zVar = lVar.f13971X;
                Long l5 = zVar.f14060b;
                if (l5 == null) {
                    zVar.f14060b = b9;
                } else if (zVar.f14061c != null || l5.longValue() > longValue) {
                    zVar.f14061c = null;
                    zVar.f14060b = b9;
                } else {
                    zVar.f14061c = b9;
                }
                Iterator it = lVar.f14046V.iterator();
                while (it.hasNext()) {
                    z zVar2 = lVar.f13971X;
                    ((o) it.next()).b(new b(zVar2.f14060b, zVar2.f14061c));
                }
                lVar.f13977s0.getAdapter().f1582a.b();
                RecyclerView recyclerView = lVar.f13976r0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f1582a.b();
                }
            }
        }
    }
}
