package com.google.android.material.datepicker;

import H0.b0;
import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public final class k extends b0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w f13967a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialButton f13968b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f13969c;

    public k(l lVar, w wVar, MaterialButton materialButton) {
        this.f13969c = lVar;
        this.f13967a = wVar;
        this.f13968b = materialButton;
    }

    public final void a(RecyclerView recyclerView, int i6) {
        if (i6 == 0) {
            recyclerView.announceForAccessibility(this.f13968b.getText());
        }
    }

    public final void b(RecyclerView recyclerView, int i6, int i9) {
        int i10;
        String str;
        l lVar = this.f13969c;
        if (i6 < 0) {
            i10 = ((LinearLayoutManager) lVar.f13977s0.getLayoutManager()).L0();
        } else {
            i10 = ((LinearLayoutManager) lVar.f13977s0.getLayoutManager()).M0();
        }
        C0647b bVar = this.f13967a.f14042d;
        Calendar d9 = C.d(bVar.f13936a.f14024a);
        d9.add(2, i10);
        lVar.f13973Z = new s(d9);
        Calendar d10 = C.d(bVar.f13936a.f14024a);
        d10.add(2, i10);
        d10.set(5, 1);
        Calendar d11 = C.d(d10);
        d11.get(2);
        d11.get(1);
        d11.getMaximum(7);
        d11.getActualMaximum(5);
        d11.getTimeInMillis();
        long timeInMillis = d11.getTimeInMillis();
        if (Build.VERSION.SDK_INT >= 24) {
            str = C.c("yMMMM", Locale.getDefault()).format(new Date(timeInMillis));
        } else {
            str = DateUtils.formatDateTime((Context) null, timeInMillis, 8228);
        }
        this.f13968b.setText(str);
    }
}
