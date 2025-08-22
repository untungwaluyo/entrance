package com.google.android.material.datepicker;

import H0.O;
import H0.Z;
import H0.o0;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import id.masook.personal.kotabaru.R;
import java.util.Calendar;
import java.util.Iterator;
import y1.C1868e;

public final class w extends O {

    /* renamed from: d  reason: collision with root package name */
    public final C0647b f14042d;

    /* renamed from: e  reason: collision with root package name */
    public final z f14043e;

    /* renamed from: f  reason: collision with root package name */
    public final C1868e f14044f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14045g;

    public w(ContextThemeWrapper contextThemeWrapper, z zVar, C0647b bVar, C1868e eVar) {
        int i6;
        s sVar = bVar.f13936a;
        s sVar2 = bVar.f13939d;
        if (sVar.compareTo(sVar2) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (sVar2.compareTo(bVar.f13937b) <= 0) {
            int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * t.f14031f;
            if (q.k0(contextThemeWrapper, 16843277)) {
                i6 = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height);
            } else {
                i6 = 0;
            }
            this.f14045g = dimensionPixelSize + i6;
            this.f14042d = bVar;
            this.f14043e = zVar;
            this.f14044f = eVar;
            i();
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    public final int a() {
        return this.f14042d.f13942g;
    }

    public final long b(int i6) {
        Calendar d9 = C.d(this.f14042d.f13936a.f14024a);
        d9.add(2, i6);
        d9.set(5, 1);
        Calendar d10 = C.d(d9);
        d10.get(2);
        d10.get(1);
        d10.getMaximum(7);
        d10.getActualMaximum(5);
        d10.getTimeInMillis();
        return d10.getTimeInMillis();
    }

    public final void e(o0 o0Var, int i6) {
        v vVar = (v) o0Var;
        C0647b bVar = this.f14042d;
        Calendar d9 = C.d(bVar.f13936a.f14024a);
        d9.add(2, i6);
        s sVar = new s(d9);
        vVar.f14040u.setText(sVar.d());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) vVar.f14041v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !sVar.equals(materialCalendarGridView.a().f14033a)) {
            t tVar = new t(sVar, this.f14043e, bVar);
            materialCalendarGridView.setNumColumns(sVar.f14027d);
            materialCalendarGridView.setAdapter((ListAdapter) tVar);
        } else {
            materialCalendarGridView.invalidate();
            t a3 = materialCalendarGridView.a();
            Iterator it = a3.f14035c.iterator();
            while (it.hasNext()) {
                a3.e(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            z zVar = a3.f14034b;
            if (zVar != null) {
                Iterator it2 = zVar.b().iterator();
                while (it2.hasNext()) {
                    a3.e(materialCalendarGridView, ((Long) it2.next()).longValue());
                }
                a3.f14035c = zVar.b();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new u(this, materialCalendarGridView));
    }

    public final o0 g(ViewGroup viewGroup, int i6) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!q.k0(viewGroup.getContext(), 16843277)) {
            return new v(linearLayout, false);
        }
        linearLayout.setLayoutParams(new Z(-1, this.f14045g));
        return new v(linearLayout, true);
    }
}
